package ir.kebabmaster.game

import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.sqrt

/**
 * Reads short microphone samples locally and reports their volume.
 * No audio is saved or uploaded.
 */
class BlowMeter {
    @Volatile
    private var running = false

    private var recorder: AudioRecord? = null
    private var readJob: Job? = null

    fun start(scope: CoroutineScope, onLevel: (Float) -> Unit) {
        if (running) return

        val sampleRate = 16_000
        val minimum = AudioRecord.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_IN_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        )
        if (minimum <= 0) return

        try {
            val audioRecord = AudioRecord(
                MediaRecorder.AudioSource.MIC,
                sampleRate,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
                maxOf(minimum * 2, 4096)
            )
            if (audioRecord.state != AudioRecord.STATE_INITIALIZED) {
                audioRecord.release()
                return
            }

            recorder = audioRecord
            audioRecord.startRecording()
            running = true

            readJob = scope.launch(Dispatchers.IO) {
                val samples = ShortArray(1024)
                while (isActive && running) {
                    val count = try {
                        audioRecord.read(samples, 0, samples.size)
                    } catch (_: Exception) {
                        -1
                    }

                    if (count > 0) {
                        var sum = 0.0
                        for (index in 0 until count) {
                            val sample = samples[index].toDouble()
                            sum += sample * sample
                        }
                        val rms = sqrt(sum / count).toFloat()
                        val normalized = (rms / 5200f).coerceIn(0f, 1f)
                        withContext(Dispatchers.Main) {
                            onLevel(normalized)
                        }
                    }
                    delay(45)
                }
            }
        } catch (_: SecurityException) {
            stop()
        } catch (_: IllegalStateException) {
            stop()
        } catch (_: Exception) {
            stop()
        }
    }

    fun stop() {
        running = false
        readJob?.cancel()
        readJob = null
        try {
            recorder?.stop()
        } catch (_: Exception) {
        }
        try {
            recorder?.release()
        } catch (_: Exception) {
        }
        recorder = null
    }
}
