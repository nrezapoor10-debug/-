package com.example.ui.reports

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import android.speech.RecognizerIntent
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import android.app.Activity
import android.content.ContextWrapper
import android.view.WindowManager
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.scale
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import android.icu.text.SimpleDateFormat
import android.icu.util.Calendar
import android.icu.util.ULocale
import java.util.Date
import java.util.Locale
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.material3.TextButton
import com.example.data.model.ClinicalReport
import com.example.data.model.ReportTemplateConfig
import com.example.ui.reports.components.ImportTemplateDialog
import com.example.ui.reports.components.NurseInfoDialog
import com.example.ui.reports.components.MedLabTableView
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ReportsScreen(
    viewModel: ReportViewModel,
    modifier: Modifier = Modifier
) {
    val guideConfig by viewModel.guideConfig.collectAsStateWithLifecycle()
    val selectedTemplate by viewModel.selectedTemplate.collectAsStateWithLifecycle()
    val selectedShift by viewModel.selectedShift.collectAsStateWithLifecycle()
    val freeText by viewModel.freeText.collectAsStateWithLifecycle()
    val patientDemographics by viewModel.patientDemographics.collectAsStateWithLifecycle()
    val nurseName by viewModel.nurseName.collectAsStateWithLifecycle()
    val nurseRole by viewModel.nurseRole.collectAsStateWithLifecycle()
    val nurseNameAndRole by viewModel.nurseNameAndRole.collectAsStateWithLifecycle()
    val isNurseInfoDialogOpen by viewModel.isNurseInfoDialogOpen.collectAsStateWithLifecycle()
    val medLabRows by viewModel.medLabRows.collectAsStateWithLifecycle()
    val savedReports by viewModel.savedReports.collectAsStateWithLifecycle()

    val isImportDialogOpen by viewModel.isImportDialogOpen.collectAsStateWithLifecycle()
    val rawJson by viewModel.rawJson.collectAsStateWithLifecycle()

    val isPreviewOpen by viewModel.isPreviewOpen.collectAsStateWithLifecycle()
    val previewContent by viewModel.previewContent.collectAsStateWithLifecycle()
    val editingReport by viewModel.editingReport.collectAsStateWithLifecycle()
    val detectedCorrections by viewModel.detectedTermCorrections.collectAsStateWithLifecycle()
    val missingSections by viewModel.missingSectionLabels.collectAsStateWithLifecycle()
    val reportToDelete by viewModel.reportToDelete.collectAsStateWithLifecycle()

    val isListening by viewModel.isListening.collectAsStateWithLifecycle()
    val dictationState by viewModel.dictationState.collectAsStateWithLifecycle()
    val speechSessionNumber by viewModel.speechSessionNumber.collectAsStateWithLifecycle()
    val speechSoundLevelBars by viewModel.speechSoundLevelBars.collectAsStateWithLifecycle()
    val isSpeechSilenceWarning by viewModel.isSpeechSilenceWarning.collectAsStateWithLifecycle()
    val speechPartialText by viewModel.speechPartialText.collectAsStateWithLifecycle()
    val speechNote by viewModel.speechNote.collectAsStateWithLifecycle()
    val showSpeechFallbackButtons by viewModel.showSpeechFallbackButtons.collectAsStateWithLifecycle()
    val speechEventLogs by viewModel.speechEventLogs.collectAsStateWithLifecycle()
    val isSpeechEnabled by viewModel.isSpeechEnabled.collectAsStateWithLifecycle()
    val isSpeechPermissionPermanentlyDenied by viewModel.isSpeechPermissionPermanentlyDenied.collectAsStateWithLifecycle()
    val showTokenConfigDialog by viewModel.showTokenConfigDialog.collectAsStateWithLifecycle()
    var showEventLogsDialog by remember { mutableStateOf(false) }
    var keyboardMicPromptText by remember { mutableStateOf<String?>(null) }

    val googleVoiceLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val matches = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val spoken = matches?.firstOrNull()?.trim()
            if (!spoken.isNullOrEmpty()) {
                viewModel.appendToFreeText(spoken)
            }
        }
    }
    val allDrugs by viewModel.allDrugs.collectAsStateWithLifecycle()
    var isBackupRestoreOpen by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    val requestKeyboardFocus by viewModel.requestKeyboardFocus.collectAsStateWithLifecycle()

    LaunchedEffect(requestKeyboardFocus) {
        if (requestKeyboardFocus) {
            try {
                focusRequester.requestFocus()
                keyboardController?.show()
            } catch (e: Exception) {
                // ignore
            }
            viewModel.consumeKeyboardFocus()
        }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            viewModel.startSpeechRecognition(context)
        } else {
            var activity: Activity? = null
            var ctx = context
            while (ctx is ContextWrapper) {
                if (ctx is Activity) {
                    activity = ctx
                    break
                }
                ctx = ctx.baseContext
            }
            val permanentlyDenied = activity != null &&
                !ActivityCompat.shouldShowRequestPermissionRationale(activity, Manifest.permission.RECORD_AUDIO)
            viewModel.setSpeechPermissionDenied(permanentlyDenied)
        }
    }

    // Stop recognition when leaving the screen
    DisposableEffect(Unit) {
        onDispose {
            viewModel.stopSpeechRecognition()
        }
    }

    // Stop recognition when app goes to background
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP || event == Lifecycle.Event.ON_PAUSE) {
                viewModel.stopSpeechRecognition()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    // Keep screen on while listening
    DisposableEffect(isListening) {
        var window: android.view.Window? = null
        var ctx = context
        while (ctx is ContextWrapper) {
            if (ctx is Activity) {
                window = ctx.window
                break
            }
            ctx = ctx.baseContext
        }
        if (isListening) {
            window?.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
        onDispose {
            window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }

    // Pulsing mic animation
    val infiniteTransition = rememberInfiniteTransition(label = "micPulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.25f,
        animationSpec = infiniteRepeatable(
            animation = tween(650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(
            animation = tween(650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    var expandedKeys by remember { mutableStateOf<Set<String>>(emptySet()) }
    val hierarchy = remember(savedReports) { buildArchiveHierarchy(savedReports) }

    LaunchedEffect(savedReports) {
        if (savedReports.isNotEmpty() && expandedKeys.isEmpty()) {
            val defaultExpanded = mutableSetOf<String>()
            val newestYear = hierarchy.firstOrNull()
            val newestMonth = newestYear?.months?.firstOrNull()
            val newestDay = newestMonth?.days?.firstOrNull()

            if (newestYear != null) {
                defaultExpanded.add("Y_${newestYear.year}")
                if (newestMonth != null) {
                    defaultExpanded.add("M_${newestYear.year}_${newestMonth.month}")
                    if (newestDay != null) {
                        defaultExpanded.add("D_${newestYear.year}_${newestMonth.month}_${newestDay.day}")
                    }
                }
            }
            expandedKeys = defaultExpanded
        }
    }

    val toggleKey = { key: String ->
        expandedKeys = if (expandedKeys.contains(key)) {
            expandedKeys - key
        } else {
            expandedKeys + key
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "دستیار پرستاری - گزارش‌ها",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = "ثبت آزاد گزارش، اصطلاح‌شناسی خودکار و بایگانی",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { isBackupRestoreOpen = true }) {
                        Icon(
                            imageVector = Icons.Default.CloudSync,
                            contentDescription = "تهیه و بازیابی نسخه پشتیبان",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = { viewModel.openImportDialog() }) {
                        Icon(
                            imageVector = Icons.Default.FileUpload,
                            contentDescription = "بارگذاری فایل راهنما و قالب‌های JSON",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(top = 6.dp, bottom = 32.dp)
        ) {
            // 1. ثبت‌کننده (یک‌بار تنظیم در حافظه دستگاه همراه با دکمه تغییر)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                    ),
                    border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Badge,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            val lineText = if (nurseNameAndRole.isNotBlank()) {
                                "ثبت‌کننده: $nurseNameAndRole"
                            } else {
                                "ثبت‌کننده: هنوز تنظیم نشده است"
                            }
                            Text(
                                text = lineText,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        TextButton(
                            onClick = { viewModel.openNurseInfoDialog() },
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "تغییر",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // 2. مشخصات بیمار
            item {
                PatientDemographicsCompactRow(
                    demographics = patientDemographics,
                    onBedOrCodeChange = viewModel::updatePatientBedOrCode,
                    onAgeChange = viewModel::updatePatientAge,
                    onGenderToggle = viewModel::updatePatientGender,
                    onAdmissionTypeToggle = viewModel::updatePatientAdmissionType
                )
            }

            // 2. شیفت کاری chips (صبح/عصر/شب)
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "شیفت کاری: ",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    listOf("صبح", "عصر", "شب").forEach { shift ->
                        val isSelected = selectedShift == shift
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.selectShift(shift) },
                            label = { Text(shift, fontSize = 12.sp) },
                            modifier = Modifier.padding(end = 6.dp)
                        )
                    }
                }
            }

            // 3. شرح گزارش (متن آزاد + تشخیص گفتار)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "شرح گزارش شیفت پرستاری:",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = { viewModel.openTokenConfig() },
                                    modifier = Modifier.size(34.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Lock,
                                        contentDescription = "تنظیمات توکن IoType",
                                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.8f),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(4.dp))

                                Surface(
                                    shape = RoundedCornerShape(20.dp),
                                    color = if (isListening) MaterialTheme.colorScheme.errorContainer.copy(alpha = pulseAlpha)
                                            else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                    modifier = if (isListening) Modifier.scale(pulseScale) else Modifier
                                ) {
                                    IconButton(
                                        onClick = {
                                            val permissionCheck = ContextCompat.checkSelfPermission(
                                                context,
                                                Manifest.permission.RECORD_AUDIO
                                            )
                                            if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                                                viewModel.toggleSpeechRecognition(context)
                                            } else {
                                                micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                            }
                                        },
                                        enabled = isSpeechEnabled,
                                        modifier = Modifier.size(36.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (isListening) Icons.Default.MicOff else Icons.Default.Mic,
                                            contentDescription = if (isListening) "توقف ضبط گفتار" else "تبدیل گفتار به متن",
                                            tint = if (!isSpeechEnabled) {
                                                MaterialTheme.colorScheme.outline
                                            } else if (isListening) {
                                                MaterialTheme.colorScheme.error
                                            } else {
                                                MaterialTheme.colorScheme.primary
                                            },
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }

                        OutlinedTextField(
                            value = freeText,
                            onValueChange = viewModel::updateFreeText,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp)
                                .focusRequester(focusRequester),
                            placeholder = {
                                Text(
                                    text = "تمام جزئیات گزارش بیمار (علائم حیاتی، هوشیاری GCS، اقدامات و وقایع، تحویل شیفت) را بنویسید یا دکمه میکروفون را فشار دهید...",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                                )
                            },
                            shape = RoundedCornerShape(10.dp)
                        )

                        // Status line under the text box at all times (long-press opens event logs dialog)
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(
                            color = if (isListening) {
                                MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.25f)
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                            },
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(
                                0.5.dp,
                                if (isListening) MaterialTheme.colorScheme.error.copy(alpha = 0.5f)
                                else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .pointerInput(Unit) {
                                    detectTapGestures(
                                        onLongPress = {
                                            showEventLogsDialog = true
                                        }
                                    )
                                }
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f, fill = false)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(8.dp)
                                                .background(
                                                    if (isListening) MaterialTheme.colorScheme.error else Color.Gray,
                                                    RoundedCornerShape(4.dp)
                                                )
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        val sessionLabel = if (speechSessionNumber > 0 && isListening) " (جلسه $speechSessionNumber)" else ""
                                        Text(
                                            text = dictationState.persianLabel + sessionLabel,
                                            fontSize = 11.sp,
                                            color = if (isListening) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    // 5-bar sound-level meter driven by onRmsChanged (throttled <= 10/s)
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(2.dp),
                                        verticalAlignment = Alignment.Bottom,
                                        modifier = Modifier.height(16.dp)
                                    ) {
                                        (1..5).forEach { barIndex ->
                                            val isActive = isListening && speechSoundLevelBars >= barIndex
                                            val barHeight = (4 + barIndex * 2.4).dp
                                            Box(
                                                modifier = Modifier
                                                    .width(3.5.dp)
                                                    .height(barHeight)
                                                    .background(
                                                        color = if (isActive) {
                                                            MaterialTheme.colorScheme.error
                                                        } else {
                                                            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                                                        },
                                                        shape = RoundedCornerShape(1.dp)
                                                    )
                                            )
                                        }
                                    }
                                }

                                // If silence persists for 8 seconds
                                if (isListening && isSpeechSilenceWarning) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "میکروفون صدایی نمی‌شنود — مجوز و میکروفون گوشی را بررسی کنید",
                                        fontSize = 10.sp,
                                        color = MaterialTheme.colorScheme.error,
                                        fontWeight = FontWeight.Medium
                                    )
                                }

                                // Live Partial text (updates instantly as speaker talks, replaced upon new partial)
                                if (speechPartialText.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Surface(
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                                        shape = RoundedCornerShape(4.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "گفتار همزمان: ",
                                                fontSize = 11.sp,
                                                color = MaterialTheme.colorScheme.primary,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = speechPartialText,
                                                fontSize = 11.sp,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                fontWeight = FontWeight.Normal,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Error message / Permission message under text box
                        if (!isListening && !speechNote.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Surface(
                                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.25f),
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
                                    Text(
                                        text = speechNote!!,
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.error,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    if (isSpeechPermissionPermanentlyDenied) {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Button(
                                            onClick = {
                                                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                                                    data = Uri.fromParts("package", context.packageName, null)
                                                }
                                                context.startActivity(intent)
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                                            shape = RoundedCornerShape(6.dp),
                                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                        ) {
                                            Text("باز کردن تنظیمات برنامه", fontSize = 11.sp)
                                        }
                                    }
                                }
                            }
                        }

                        // Fallback buttons: after 3 consecutive empty sessions or unrecoverable error
                        if (showSpeechFallbackButtons) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                // ویس با پنجره‌ی گوگل
                                OutlinedButton(
                                    onClick = {
                                        try {
                                            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                                                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "fa-IR")
                                                putExtra(RecognizerIntent.EXTRA_PROMPT, "صحبت کنید")
                                            }
                                            googleVoiceLauncher.launch(intent)
                                        } catch (e: ActivityNotFoundException) {
                                            keyboardMicPromptText = "برنامه‌ای برای نمایش پنجره صوتی گوگل یافت نشد."
                                        }
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp)
                                ) {
                                    Icon(Icons.Default.Mic, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("ویس با پنجره‌ی گوگل", fontSize = 11.sp, maxLines = 1)
                                }

                                // میکروفون کیبورد
                                OutlinedButton(
                                    onClick = {
                                        keyboardMicPromptText = "روی میکروفون کیبورد بزنید"
                                        try {
                                            focusRequester.requestFocus()
                                            keyboardController?.show()
                                        } catch (e: Exception) {
                                            // ignore
                                        }
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp)
                                ) {
                                    Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("میکروفون کیبورد", fontSize = 11.sp, maxLines = 1)
                                }
                            }
                        }

                        if (!keyboardMicPromptText.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = keyboardMicPromptText!!,
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // 4. جدول داروها و آزمایشات (اختیاری)
            item {
                MedLabTableView(
                    rows = medLabRows,
                    allDrugs = allDrugs,
                    onAddRow = { viewModel.addMedLabRow() },
                    onRemoveRow = { id -> viewModel.removeMedLabRow(id) },
                    onUpdateRowName = { id, name -> viewModel.updateMedLabRowName(id, name) },
                    onUpdateRowDoseAmount = { id, dose -> viewModel.updateMedLabRowDoseAmount(id, dose) },
                    onUpdateRowRoute = { id, route -> viewModel.updateMedLabRowRoute(id, route) },
                    onUpdateRowCustomRoute = { id, customRoute -> viewModel.updateMedLabRowCustomRoute(id, customRoute) },
                    onUpdateRowTime = { id, time -> viewModel.updateMedLabRowTime(id, time) },
                    onToggleExpandReference = { id -> viewModel.toggleMedLabRowReference(id) }
                )
            }

            // 5. دکمه پیش‌نمایش و ویرایش گزارش
            item {
                Button(
                    onClick = { viewModel.buildAndOpenPreview() },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Visibility,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "پیش‌نمایش و ویرایش گزارش",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(6.dp))
            }

            // 6. بایگانی گزارش‌های ثبت‌شده
            item {
                Text(
                    text = "بایگانی گزارش‌های ثبت‌شده (${savedReports.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (savedReports.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Description,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(44.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "هیچ گزارشی ذخیره نشده است",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "با تکمیل شرح گزارش، داروها و فشردن دکمه پیش‌نمایش، می‌توانید گزارش شیفت را ذخیره نمایید.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                hierarchy.forEach { yearGroup ->
                    val yearKey = "Y_${yearGroup.year}"
                    val isYearExpanded = expandedKeys.contains(yearKey)

                    item(key = yearKey) {
                        YearGroupHeader(
                            year = yearGroup.year,
                            totalCount = yearGroup.totalReportsCount,
                            isExpanded = isYearExpanded,
                            onToggle = { toggleKey(yearKey) }
                        )
                    }

                    if (isYearExpanded) {
                        yearGroup.months.forEach { monthGroup ->
                            val monthKey = "M_${yearGroup.year}_${monthGroup.month}"
                            val isMonthExpanded = expandedKeys.contains(monthKey)

                            item(key = monthKey) {
                                MonthGroupHeader(
                                    monthName = monthGroup.monthName,
                                    totalCount = monthGroup.totalReportsCount,
                                    isExpanded = isMonthExpanded,
                                    onToggle = { toggleKey(monthKey) }
                                )
                            }

                            if (isMonthExpanded) {
                                monthGroup.days.forEach { dayGroup ->
                                    val dayKey = "D_${yearGroup.year}_${monthGroup.month}_${dayGroup.day}"
                                    val isDayExpanded = expandedKeys.contains(dayKey)

                                    item(key = dayKey) {
                                        DayGroupHeader(
                                            dayLabel = dayGroup.dayLabel,
                                            totalCount = dayGroup.reports.size,
                                            isExpanded = isDayExpanded,
                                            onToggle = { toggleKey(dayKey) }
                                        )
                                    }

                                    if (isDayExpanded) {
                                        items(dayGroup.reports, key = { it.id }) { report ->
                                            val dateInfo = getReportDateInfo(report.timestampMillis)
                                            ReportHistoryCard(
                                                report = report,
                                                timeFormatted = dateInfo.timeFormatted,
                                                onClick = { viewModel.openExistingReport(report) },
                                                onDelete = { viewModel.requestDeleteReport(report) }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Voice Event Logs Dialog (Triggered by long-press on speech status line)
    if (showEventLogsDialog) {
        val clipboardManager = LocalClipboardManager.current
        AlertDialog(
            onDismissRequest = { showEventLogsDialog = false },
            title = {
                Text(
                    text = "گزارش رویدادهای صوتی (۳۰ رویداد اخیر)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 350.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    if (speechEventLogs.isEmpty()) {
                        Text(
                            text = "هیچ رویدادی ثبت نشده است.",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    } else {
                        speechEventLogs.forEachIndexed { index, log ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "${index + 1}. ${log.eventName}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = log.time,
                                        fontSize = 10.sp,
                                        color = Color.Gray
                                    )
                                }
                                val details = buildList {
                                    if (log.errorCode != null) add("کد خطا: ${log.errorCode}")
                                    if (log.textLength != null) add("طول متن: ${log.textLength}")
                                    if (log.detail.isNotBlank()) add(log.detail)
                                }.joinToString(" | ")
                                if (details.isNotBlank()) {
                                    Text(
                                        text = details,
                                        fontSize = 10.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                HorizontalDivider(modifier = Modifier.padding(top = 4.dp), thickness = 0.5.dp)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val fullLog = speechEventLogs.joinToString("\n") { log ->
                            val codeStr = if (log.errorCode != null) " [کد: ${log.errorCode}]" else ""
                            val lenStr = if (log.textLength != null) " [طول: ${log.textLength}]" else ""
                            val detailStr = if (log.detail.isNotBlank()) " (${log.detail})" else ""
                            "${log.time} - ${log.eventName}$codeStr$lenStr$detailStr"
                        }
                        clipboardManager.setText(AnnotatedString(fullLog))
                        showEventLogsDialog = false
                    }
                ) {
                    Text("کپی", fontSize = 12.sp)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEventLogsDialog = false }) {
                    Text("بستن", fontSize = 12.sp)
                }
            }
        )
    }

    // IoType Realtime ASR Token Dialog
    if (showTokenConfigDialog) {
        val (savedToken, savedType) = remember(showTokenConfigDialog) { viewModel.getIoTypeToken(context) }
        var tokenInput by remember(showTokenConfigDialog) { mutableStateOf(savedToken) }
        var selectedType by remember(showTokenConfigDialog) { mutableStateOf(if (savedType.isNotBlank()) savedType else "flash_token") }

        AlertDialog(
            onDismissRequest = { viewModel.closeTokenConfig() },
            title = {
                Text(
                    text = "تنظیمات تایپ صوتی زنده IoType",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = "تبدیل زنده گفتار به متن همزمان از طریق سوکت امن IoType انجام می‌شود. لطفاً توکن خود را از داشبورد iotype.com دریافت و در کادر زیر وارد کنید.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "نوع توکن:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedType == "flash_token",
                            onClick = { selectedType = "flash_token" },
                            label = { Text("Flash Token (امن‌تر)", fontSize = 11.sp) }
                        )
                        FilterChip(
                            selected = selectedType == "access_token",
                            onClick = { selectedType = "access_token" },
                            label = { Text("Access Token", fontSize = 11.sp) }
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = tokenInput,
                        onValueChange = { tokenInput = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("توکن IoType", fontSize = 12.sp) },
                        placeholder = { Text("مثال: فلش توکن یا 1|xxxx...", fontSize = 11.sp) },
                        shape = RoundedCornerShape(8.dp),
                        singleLine = false,
                        maxLines = 3
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "سرور: wss://iotype.com/socket/realtime\nمدل فعال: io-fa (فارسی)",
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.outline
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.saveIoTypeToken(context, tokenInput, selectedType)
                    }
                ) {
                    Text("ذخیره توکن", fontSize = 12.sp)
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.closeTokenConfig() }) {
                    Text("بستن", fontSize = 12.sp)
                }
            }
        )
    }

    // JSON Import Dialog
    if (isImportDialogOpen) {
        ImportTemplateDialog(
            currentJson = rawJson,
            onImportJson = { jsonStr -> viewModel.importCustomGuideJson(jsonStr) },
            onResetDefault = { viewModel.resetGuideToDefault() },
            onDismiss = { viewModel.closeImportDialog() }
        )
    }

    // Preview & Free Text Edit Dialog
    if (isPreviewOpen) {
        val currentReport = editingReport
        val isLocked = currentReport?.isLocked() == true

        Dialog(onDismissRequest = { viewModel.closePreview() }) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .padding(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = if (isLocked) "مشاهده گزارش بایگانی‌شده (قفل‌شده)"
                        else if (currentReport == null) "پیش‌نمایش و ویرایش متن گزارش"
                        else "مشاهده و ویرایش گزارش ذخیره‌شده",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isLocked) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    if (isLocked) {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.25f)
                            ),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.6f)),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Lock,
                                        contentDescription = "قفل شده",
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "این گزارش پس از ۱۰ ساعت از ثبت، قفل شده و دیگر قابل ویرایش یا حذف نیست.",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onErrorContainer,
                                        lineHeight = 18.sp
                                    )
                                }
                                if (currentReport?.nurseNameAndRole?.isNotBlank() == true) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "👤 ثبت‌شده توسط: ${currentReport.nurseNameAndRole}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                }
                            }
                        }
                    } else if (currentReport != null) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AccountCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "ثبت‌کننده: ${currentReport.nurseNameAndRole.ifBlank { "ثبت‌نشده" }}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    } else {
                        // New Report Preview: Read-only registrant line with change button
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Badge,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "ثبت‌کننده: ${if (nurseNameAndRole.isNotBlank()) nurseNameAndRole else "تنظیم‌نشده (هنگام ذخیره درخواست می‌شود)"}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            TextButton(
                                onClick = { viewModel.openNurseInfoDialog() },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text("تغییر", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Text(
                            text = "می‌توانید متن زیر را قبل از ثبت نهایی آزادانه ویرایش کنید:",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = previewContent,
                        onValueChange = { if (!isLocked) viewModel.updatePreviewContent(it) },
                        readOnly = isLocked,
                        enabled = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    if (!isLocked && missingSections.isNotEmpty()) {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFFFF8E1)
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                missingSections.forEach { label ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(vertical = 2.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Info,
                                            contentDescription = null,
                                            tint = Color(0xFFF57F17),
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "این بخش شاید جا افتاده باشد: $label",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color(0xFFE65100)
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                    }

                    if (!isLocked && detectedCorrections.isNotEmpty()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.AutoFixHigh,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "پیشنهادات اصلاح واژگان (لمس کنید تا جایگزین شود):",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                detectedCorrections.forEach { item ->
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.clickable {
                                            viewModel.applyTerminologyCorrection(item.wrong, item.correct)
                                        }
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = "«${item.wrong}» ← «${item.correct}»",
                                                color = Color.White,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                    }



                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(onClick = { viewModel.closePreview() }) {
                            Text(if (isLocked) "بستن" else "انصراف")
                        }

                        if (!isLocked) {
                            val canSave = previewContent.isNotBlank()

                            Button(
                                onClick = { viewModel.saveCurrentReport() },
                                enabled = canSave,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    disabledContainerColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.height(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (currentReport == null) "ذخیره گزارش" else "به‌روزرسانی گزارش",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }


    // Delete Confirmation Dialog
    reportToDelete?.let { report ->
        AlertDialog(
            onDismissRequest = { viewModel.dismissDeleteConfirmation() },
            title = {
                Text(
                    text = "حذف گزارش",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "آیا از حذف این گزارش مطمئن هستید؟ این عمل غیرقابل بازگشت است."
                )
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.confirmDeleteReport() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("حذف شود")
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { viewModel.dismissDeleteConfirmation() }) {
                    Text("انصراف")
                }
            }
        )
    }

    // Local Backup & Restore Dialog
    if (isBackupRestoreOpen) {
        com.example.ui.backup.BackupRestoreDialog(
            drugs = allDrugs,
            reports = savedReports,
            onRestoreCompleted = {
                // UI automatically updates
            },
            onDismiss = { isBackupRestoreOpen = false }
        )
    }

    // Nurse Info Dialog (one-time setup or edited via "تغییر")
    if (isNurseInfoDialogOpen) {
        NurseInfoDialog(
            initialName = nurseName,
            initialRole = nurseRole,
            onConfirm = { name, role -> viewModel.saveNurseInfo(name, role) },
            onDismiss = { viewModel.closeNurseInfoDialog() }
        )
    }
}

@Composable
fun YearGroupHeader(
    year: Int,
    totalCount: Int,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    Surface(
        onClick = onToggle,
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowDown else Icons.Default.KeyboardArrowLeft,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "سال $year",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "$totalCount گزارش",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
    }
}

@Composable
fun MonthGroupHeader(
    monthName: String,
    totalCount: Int,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    Surface(
        onClick = onToggle,
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f),
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, top = 2.dp, bottom = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowDown else Icons.Default.KeyboardArrowLeft,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "ماه $monthName",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
            Text(
                text = "$totalCount گزارش",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.outline
            )
        }
    }
}

@Composable
fun DayGroupHeader(
    dayLabel: String,
    totalCount: Int,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    Surface(
        onClick = onToggle,
        shape = RoundedCornerShape(6.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, top = 2.dp, bottom = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowDown else Icons.Default.KeyboardArrowLeft,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "روز $dayLabel",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = "$totalCount ثبت",
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.outline
            )
        }
    }
}

@Composable
fun ReportHistoryCard(
    report: ClinicalReport,
    timeFormatted: String,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    val isLocked = report.isLocked()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 32.dp, top = 2.dp, bottom = 4.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
        border = BorderStroke(
            0.5.dp,
            if (isLocked) MaterialTheme.colorScheme.outline.copy(alpha = 0.3f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = report.patientCode,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }

                    if (isLocked) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "قفل‌شده",
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(12.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "قفل‌شده (۱۰ ساعت+)",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        }
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ساعت $timeFormatted",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.outline
                    )

                    if (!isLocked) {
                        IconButton(
                            onClick = onDelete,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "حذف گزارش",
                                tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    } else {
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            if (report.nurseNameAndRole.isNotBlank()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "پرستار: ${report.nurseNameAndRole}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Text(
                text = report.formattedContent,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isLocked) "مشاهده (فقط خواندنی) 🔒" else "مشاهده و ویرایش ✏️",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isLocked) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

data class ReportDateInfo(
    val year: Int,
    val month: Int,
    val monthName: String,
    val day: Int,
    val dayLabel: String,
    val timeFormatted: String
)

fun getReportDateInfo(timestampMillis: Long): ReportDateInfo {
    return try {
        val persianLocale = ULocale("fa_IR@calendar=persian")
        val cal = Calendar.getInstance(persianLocale)
        cal.timeInMillis = timestampMillis

        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH) + 1
        val day = cal.get(Calendar.DAY_OF_MONTH)

        val monthNames = arrayOf(
            "فروردین", "اردیبهشت", "خرداد",
            "تیر", "مرداد", "شهریور",
            "مهر", "آبان", "آذر",
            "دی", "بهمن", "اسفند"
        )
        val monthName = if (month in 1..12) monthNames[month - 1] else "ماه $month"

        val timeSdf = SimpleDateFormat("HH:mm", Locale.US)
        val timeFormatted = timeSdf.format(Date(timestampMillis))

        ReportDateInfo(
            year = year,
            month = month,
            monthName = monthName,
            day = day,
            dayLabel = "$day $monthName",
            timeFormatted = timeFormatted
        )
    } catch (e: Exception) {
        val sdf = SimpleDateFormat("yyyy/MM/dd", Locale.US)
        val timeSdf = SimpleDateFormat("HH:mm", Locale.US)
        val dateStr = sdf.format(Date(timestampMillis))
        val parts = dateStr.split("/")
        val year = parts.getOrNull(0)?.toIntOrNull() ?: 1405
        val month = parts.getOrNull(1)?.toIntOrNull() ?: 1
        val day = parts.getOrNull(2)?.toIntOrNull() ?: 1
        ReportDateInfo(
            year = year,
            month = month,
            monthName = "ماه $month",
            day = day,
            dayLabel = "$day / $month",
            timeFormatted = timeSdf.format(Date(timestampMillis))
        )
    }
}

data class DayGroup(
    val day: Int,
    val dayLabel: String,
    val reports: List<ClinicalReport>
)

data class MonthGroup(
    val month: Int,
    val monthName: String,
    val days: List<DayGroup>,
    val totalReportsCount: Int
)

data class YearGroup(
    val year: Int,
    val months: List<MonthGroup>,
    val totalReportsCount: Int
)

fun buildArchiveHierarchy(reports: List<ClinicalReport>): List<YearGroup> {
    if (reports.isEmpty()) return emptyList()

    val byYear = reports.groupBy { getReportDateInfo(it.timestampMillis).year }

    return byYear.map { (year, yearReports) ->
        val byMonth = yearReports.groupBy { getReportDateInfo(it.timestampMillis).month }

        val monthGroups = byMonth.map { (month, monthReports) ->
            val byDay = monthReports.groupBy { getReportDateInfo(it.timestampMillis).day }

            val dayGroups = byDay.map { (day, dayReports) ->
                val dateInfo = getReportDateInfo(dayReports.first().timestampMillis)
                DayGroup(
                    day = day,
                    dayLabel = dateInfo.dayLabel,
                    reports = dayReports.sortedByDescending { it.timestampMillis }
                )
            }.sortedByDescending { it.day }

            val firstDateInfo = monthReports.firstOrNull()?.let { getReportDateInfo(it.timestampMillis) }
            MonthGroup(
                month = month,
                monthName = firstDateInfo?.monthName ?: "ماه $month",
                days = dayGroups,
                totalReportsCount = monthReports.size
            )
        }.sortedByDescending { it.month }

        YearGroup(
            year = year,
            months = monthGroups,
            totalReportsCount = yearReports.size
        )
    }.sortedByDescending { it.year }
}

@Composable
fun CompactTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
            )
        },
        singleLine = singleLine,
        keyboardOptions = keyboardOptions,
        textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
        shape = RoundedCornerShape(8.dp),
        colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = modifier
    )
}


@Composable
fun PatientDemographicsCompactRow(
    demographics: PatientDemographics,
    onBedOrCodeChange: (String) -> Unit,
    onAgeChange: (String) -> Unit,
    onGenderToggle: (String) -> Unit,
    onAdmissionTypeToggle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
        ),
        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp)
                .horizontalScroll(rememberScrollState()),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "مشخصات بیمار:",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            // 1. کد بیمار / تخت
            CompactTextField(
                value = demographics.bedOrCode,
                onValueChange = onBedOrCodeChange,
                placeholder = "کد بیمار / تخت",
                modifier = Modifier.width(105.dp)
            )

            // 2. سن
            CompactTextField(
                value = demographics.age,
                onValueChange = onAgeChange,
                placeholder = "سن",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.width(60.dp)
            )

            // 3. جنسیت (chips: مرد/زن)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                listOf("مرد", "زن").forEach { gender ->
                    val isSelected = demographics.gender == gender
                    FilterChip(
                        selected = isSelected,
                        onClick = { onGenderToggle(gender) },
                        label = { Text(gender, fontSize = 11.sp) },
                        modifier = Modifier.height(34.dp)
                    )
                }
            }

            // 4. نوع پذیرش (chips: اورژانس/کلینیک/انتقالی)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                listOf("اورژانس", "کلینیک", "انتقالی").forEach { admission ->
                    val isSelected = demographics.admissionType == admission
                    FilterChip(
                        selected = isSelected,
                        onClick = { onAdmissionTypeToggle(admission) },
                        label = { Text(admission, fontSize = 11.sp) },
                        modifier = Modifier.height(34.dp)
                    )
                }
            }
        }
    }
}

