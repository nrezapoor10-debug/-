package com.example.ui.reports

import android.annotation.SuppressLint
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import okio.ByteString.Companion.toByteString
import org.json.JSONObject
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.concurrent.TimeUnit
import kotlin.math.log10
import kotlin.math.sqrt

/**
 * Listener for IoType Realtime ASR events.
 */
interface IoTypeListener {
    fun onConnecting()
    fun onAuthorized(sampleRate: Int, model: String)
    fun onPartial(partialText: String)
    fun onFinal(finalText: String)
    fun onSoundLevel(bars: Int, rmsDb: Float)
    fun onSilenceWarning(isSilent: Boolean)
    fun onError(errorMessage: String, isAuthError: Boolean = false)
    fun onClosed()
}

/**
 * Service for streaming live Persian speech-to-text via IoType WebSocket API.
 *
 * Endpoint: wss://iotype.com/socket/realtime
 * Model: io-fa
 * Audio format: Raw binary PCM 16-bit, little-endian, mono, 20ms frames
 */
class IoTypeRealtimeService(
    private val listener: IoTypeListener
) {
    companion object {
        const val WSS_URL = "wss://iotype.com/socket/realtime"
        const val MODEL_PERSIAN = "io-fa"
    }

    private val mainHandler = Handler(Looper.getMainLooper())
    private var webSocket: WebSocket? = null
    private var okHttpClient: OkHttpClient? = null

    private var audioRecord: AudioRecord? = null
    @Volatile
    private var isRecording = false
    private var recordingThread: Thread? = null

    private var targetSampleRate = 16000
    private var lastRmsUpdateTime = 0L
    private var lastAudibleTime = 0L
    private var isSilenceWarningActive = false

    private val silenceCheckerRunnable = object : Runnable {
        override fun run() {
            if (isRecording) {
                val now = SystemClock.elapsedRealtime()
                if (lastAudibleTime > 0L && (now - lastAudibleTime >= 8000L)) {
                    if (!isSilenceWarningActive) {
                        isSilenceWarningActive = true
                        mainHandler.post { listener.onSilenceWarning(true) }
                    }
                }
                mainHandler.postDelayed(this, 1000L)
            }
        }
    }

    /**
     * Connect to IoType Realtime WebSocket and authenticate with Flash Token or Access Token.
     */
    fun start(token: String, tokenType: String = "flash_token", model: String = MODEL_PERSIAN) {
        stop()

        mainHandler.post { listener.onConnecting() }

        val client = OkHttpClient.Builder()
            .readTimeout(0, TimeUnit.MILLISECONDS)
            .writeTimeout(10, TimeUnit.SECONDS)
            .connectTimeout(15, TimeUnit.SECONDS)
            .pingInterval(15, TimeUnit.SECONDS)
            .build()
        okHttpClient = client

        val request = Request.Builder()
            .url(WSS_URL)
            .build()

        webSocket = client.newWebSocket(request, object : WebSocketListener() {
            override fun onOpen(ws: WebSocket, response: Response) {
                // Step 1: Send handshake configuration text frame
                try {
                    val configJson = JSONObject().apply {
                        put("config", JSONObject().apply {
                            put("model", model)
                            put("type", tokenType)
                            put("token", token.trim())
                        })
                    }
                    ws.send(configJson.toString())
                } catch (e: Exception) {
                    mainHandler.post {
                        listener.onError("خطا در ایجاد بسته پیکربندی: ${e.message}")
                    }
                }
            }

            override fun onMessage(ws: WebSocket, text: String) {
                try {
                    val json = JSONObject(text)

                    // Step 2: Check authorization reply
                    if (json.has("status") && json.optString("status") == "authorized") {
                        val sampleRate = json.optInt("sample_rate", 16000)
                        val authorizedModel = json.optString("model", model)
                        targetSampleRate = sampleRate

                        mainHandler.post {
                            listener.onAuthorized(sampleRate, authorizedModel)
                        }

                        // Step 3: Start streaming audio at the negotiated sample rate
                        startAudioCapture(sampleRate)
                        return
                    }

                    // Check for authorization or server error
                    if (json.has("error")) {
                        val error = json.optString("error")
                        val isAuth = error == "unauthorized"
                        val errorMsg = if (isAuth) {
                            "خطای احراز هویت در IoType: توکن نامعتبر یا منقضی است یا اعتبار حساب پایان یافته است."
                        } else {
                            "خطای سرور IoType: $error"
                        }
                        mainHandler.post {
                            listener.onError(errorMsg, isAuthError = isAuth)
                        }
                        return
                    }

                    // Step 4: Live Partial Text (Interim hypothesis)
                    if (json.has("partial")) {
                        val partial = json.optString("partial")
                        mainHandler.post {
                            listener.onPartial(partial)
                        }
                    }

                    // Step 5: Settled Final Text (Utterance completed)
                    if (json.has("text")) {
                        val finalText = json.optString("text")
                        mainHandler.post {
                            listener.onFinal(finalText)
                        }
                    }
                } catch (e: Exception) {
                    // Ignore non-fatal JSON parse glitches
                }
            }

            override fun onFailure(ws: WebSocket, t: Throwable, response: Response?) {
                mainHandler.post {
                    val msg = t.message ?: "اتصال برقرار نشد"
                    listener.onError("خطا در ارتباط زنده با سرور IoType: $msg")
                }
                stop()
            }

            override fun onClosed(ws: WebSocket, code: Int, reason: String) {
                mainHandler.post {
                    listener.onClosed()
                }
            }
        })
    }

    @SuppressLint("MissingPermission")
    private fun startAudioCapture(sampleRate: Int) {
        if (isRecording) return

        val channelConfig = AudioFormat.CHANNEL_IN_MONO
        val audioFormat = AudioFormat.ENCODING_PCM_16BIT

        // Frame size: 20 ms -> sampleRate / 50 samples
        val targetFrameSamples = sampleRate / 50
        val targetFrameBytes = targetFrameSamples * 2

        // Determine if hardware supports target rate directly or needs resampling
        val minBufferSize = AudioRecord.getMinBufferSize(sampleRate, channelConfig, audioFormat)
        val useDirectRate = minBufferSize > 0

        val captureRate = if (useDirectRate) sampleRate else {
            if (AudioRecord.getMinBufferSize(16000, channelConfig, audioFormat) > 0) 16000 else 44100
        }

        val effectiveMinBufferSize = AudioRecord.getMinBufferSize(captureRate, channelConfig, audioFormat)
        if (effectiveMinBufferSize <= 0) {
            mainHandler.post {
                listener.onError("میکروفون از نرخ نمونه‌برداری $captureRate پشتیبانی نمی‌کند.")
            }
            return
        }

        val captureFrameSamples = captureRate / 50
        val bufferSize = maxOf(effectiveMinBufferSize, captureFrameSamples * 4)

        try {
            audioRecord = AudioRecord(
                MediaRecorder.AudioSource.VOICE_RECOGNITION,
                captureRate,
                channelConfig,
                audioFormat,
                bufferSize
            )

            if (audioRecord?.state != AudioRecord.STATE_INITIALIZED) {
                mainHandler.post {
                    listener.onError("خطا در راه‌اندازی ضبط‌کننده صدا. ممکن است برنامه دیگری در حال استفاده از میکروفون باشد.")
                }
                audioRecord?.release()
                audioRecord = null
                return
            }

            audioRecord?.startRecording()
            isRecording = true
            lastAudibleTime = SystemClock.elapsedRealtime()
            isSilenceWarningActive = false

            mainHandler.removeCallbacks(silenceCheckerRunnable)
            mainHandler.postDelayed(silenceCheckerRunnable, 1000L)

            recordingThread = Thread({
                val captureBuffer = ShortArray(captureFrameSamples)

                while (isRecording && !Thread.currentThread().isInterrupted) {
                    var readSamples = 0
                    while (readSamples < captureFrameSamples && isRecording) {
                        val result = audioRecord?.read(captureBuffer, readSamples, captureFrameSamples - readSamples) ?: -1
                        if (result > 0) {
                            readSamples += result
                        } else {
                            break
                        }
                    }

                    if (readSamples == captureFrameSamples && isRecording) {
                        // Calculate RMS sound level
                        var sum = 0.0
                        for (i in 0 until captureFrameSamples) {
                            val v = captureBuffer[i].toDouble()
                            sum += v * v
                        }
                        val rms = sqrt(sum / captureFrameSamples)
                        val rmsDb = if (rms > 0) (20 * log10(rms)).toFloat() else 0f

                        val now = SystemClock.elapsedRealtime()
                        if (now - lastRmsUpdateTime >= 100L) {
                            lastRmsUpdateTime = now
                            val bars = when {
                                rmsDb < 20.0f -> 0
                                rmsDb < 35.0f -> 1
                                rmsDb < 50.0f -> 2
                                rmsDb < 65.0f -> 3
                                rmsDb < 80.0f -> 4
                                else -> 5
                            }

                            if (bars > 0) {
                                lastAudibleTime = now
                                if (isSilenceWarningActive) {
                                    isSilenceWarningActive = false
                                    mainHandler.post { listener.onSilenceWarning(false) }
                                }
                            }

                            mainHandler.post {
                                listener.onSoundLevel(bars, rmsDb)
                            }
                        }

                        // Resample if capture rate doesn't match target rate
                        val pcmSamples = if (captureRate == sampleRate) {
                            captureBuffer
                        } else {
                            resampleLinear(captureBuffer, captureRate, sampleRate)
                        }

                        // Convert to Little-Endian 16-bit PCM ByteString
                        val byteBuffer = ByteBuffer.allocate(pcmSamples.size * 2).order(ByteOrder.LITTLE_ENDIAN)
                        for (sample in pcmSamples) {
                            byteBuffer.putShort(sample)
                        }
                        val byteString = byteBuffer.array().toByteString()

                        // Send raw binary frame
                        webSocket?.send(byteString)
                    }
                }
            }, "IoTypeAudioCapture").apply {
                priority = Thread.MAX_PRIORITY
                start()
            }
        } catch (e: Exception) {
            mainHandler.post {
                listener.onError("خطا در ضبط صدا: ${e.message}")
            }
        }
    }

    private fun resampleLinear(input: ShortArray, inRate: Int, outRate: Int): ShortArray {
        val outLength = (input.size.toLong() * outRate / inRate).toInt()
        val output = ShortArray(outLength)
        for (i in 0 until outLength) {
            val srcIndex = (i.toDouble() * inRate) / outRate
            val indexFloor = srcIndex.toInt()
            val frac = srcIndex - indexFloor
            val s1 = input[indexFloor.coerceIn(0, input.size - 1)].toDouble()
            val s2 = input[(indexFloor + 1).coerceIn(0, input.size - 1)].toDouble()
            val interpolated = s1 + (s2 - s1) * frac
            output[i] = interpolated.toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return output
    }

    /**
     * Gracefully end speech session by sending eof and closing socket.
     */
    fun stop() {
        isRecording = false
        mainHandler.removeCallbacks(silenceCheckerRunnable)

        try {
            recordingThread?.interrupt()
            recordingThread = null
        } catch (e: Exception) {
            // ignore
        }

        try {
            audioRecord?.stop()
            audioRecord?.release()
            audioRecord = null
        } catch (e: Exception) {
            // ignore
        }

        val ws = webSocket
        if (ws != null) {
            try {
                // Step 8: Send {"eof": 1} to flush the decoder
                ws.send("{\"eof\": 1}")
                // Give server time to deliver final trailing transcript
                mainHandler.postDelayed({
                    try {
                        ws.close(1000, "Normal closure")
                    } catch (e: Exception) {
                        // ignore
                    }
                }, 1200L)
            } catch (e: Exception) {
                try {
                    ws.close(1000, "Error closure")
                } catch (ignore: Exception) {}
            }
            webSocket = null
        }
    }
}
