package com.example.ui.backup

import android.net.Uri
import android.provider.OpenableColumns
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.backup.BackupManager
import com.example.data.backup.DatabaseBackup
import com.example.data.backup.RestoreResult
import com.example.data.model.ClinicalReport
import com.example.data.model.Drug
import com.example.ui.components.RawDataTextField
import kotlinx.coroutines.launch

@Composable
fun BackupRestoreDialog(
    drugs: List<Drug>,
    reports: List<ClinicalReport>,
    onRestoreCompleted: (RestoreResult) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0: Backup / Share, 1: Restore
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val scope = rememberCoroutineScope()

    var isRestoring by remember { mutableStateOf(false) }
    var restoreInputMethod by remember { mutableIntStateOf(0) } // 0: Pick File, 1: Paste Text
    var pastedRestoreJson by remember { mutableStateOf("") }
    var pickedFileName by remember { mutableStateOf<String?>(null) }
    var pickedFileJson by remember { mutableStateOf<String?>(null) }
    var parsedPreviewBackup by remember { mutableStateOf<DatabaseBackup?>(null) }
    var parseError by remember { mutableStateOf<String?>(null) }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            try {
                var fileName = "فایل نسخه پشتیبان"
                if (uri.scheme == "content") {
                    val cursor = context.contentResolver.query(uri, null, null, null, null)
                    cursor?.use { c ->
                        if (c.moveToFirst()) {
                            val nameIndex = c.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                            if (nameIndex != -1) fileName = c.getString(nameIndex)
                        }
                    }
                }
                pickedFileName = fileName

                val content = context.contentResolver.openInputStream(it)?.use { stream ->
                    String(stream.readBytes(), Charsets.UTF_8)
                }

                if (!content.isNullOrBlank()) {
                    pickedFileJson = content
                    try {
                        val parsed = BackupManager.parseBackupJson(content)
                        parsedPreviewBackup = parsed
                        parseError = null
                        Toast.makeText(context, "فایل پشتیبان با موفقیت بارگذاری شد.", Toast.LENGTH_SHORT).show()
                    } catch (e: Exception) {
                        parseError = "قالب فایل نامعتبر است: ${e.localizedMessage}"
                        parsedPreviewBackup = null
                    }
                } else {
                    parseError = "فایل انتخابی خالی است"
                }
            } catch (e: Exception) {
                parseError = "خطا در خواندن فایل: ${e.localizedMessage}"
            }
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Dialog(onDismissRequest = onDismiss) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier
                    .fillMaxWidth(0.98f)
                    .padding(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Top Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (selectedTab == 0) Icons.Default.CloudUpload else Icons.Default.CloudDownload,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "پشتیبان‌گیری و بازیابی پایگاه داده",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "بستن")
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Tab Navigation
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ) {
                        TabRow(
                            selectedTabIndex = selectedTab,
                            containerColor = Color.Transparent
                        ) {
                            Tab(
                                selected = selectedTab == 0,
                                onClick = { selectedTab = 0 },
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.CloudUpload,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("تهیه نسخه پشتیبان", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    }
                                }
                            )
                            Tab(
                                selected = selectedTab == 1,
                                onClick = { selectedTab = 1 },
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Restore,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("بازیابی از پشتیبان", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    }
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // ==========================================
                    // TAB 0: CREATE BACKUP & SHARE
                    // ==========================================
                    if (selectedTab == 0) {
                        val lockedCount = reports.count { it.isLocked() }
                        val unlockedCount = reports.size - lockedCount

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Security,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "خلاصه اطلاعات برای پشتیبان‌گیری محلی",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("پروتکل‌های دارویی فعال:", fontSize = 12.sp)
                                    Text("${drugs.size} دارو", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("کل گزارش‌های بالینی ثبت‌شده:", fontSize = 12.sp)
                                    Text("${reports.size} گزارش", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("گزارش‌های قفل‌شده (بایگانی دائم):", fontSize = 11.sp, color = MaterialTheme.colorScheme.error)
                                    Text("$lockedCount گزارش", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = MaterialTheme.colorScheme.error)
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("گزارش‌های فعال و باز:", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("$unlockedCount گزارش", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "با فشردن دکمه زیر، فایل کامل JSON پشتیبان ایجاد شده و منوی اشتراک‌گذاری سیستم (Google Drive، تلگرام، پیام‌رسان‌ها یا حافظه داخلی) جهت ذخیره امن باز خواهد شد.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = {
                                BackupManager.shareBackup(context, drugs, reports)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(imageVector = Icons.Default.Share, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("تهیه نسخه پشتیبان و اشتراک‌گذاری فایل", fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedButton(
                            onClick = {
                                val jsonStr = BackupManager.generateBackupJson(drugs, reports)
                                clipboardManager.setText(AnnotatedString(jsonStr))
                                Toast.makeText(context, "متن کامل نسخه پشتیبان (JSON) در حافظه کپی شد.", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("کپی مستقیم متن JSON در حافظه موقت", fontSize = 12.sp)
                        }
                    }

                    // ==========================================
                    // TAB 1: RESTORE BACKUP
                    // ==========================================
                    if (selectedTab == 1) {
                        Text(
                            text = "روش وارد کردن فایل پشتیبان را انتخاب کنید:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(modifier = Modifier.fillMaxWidth()) {
                            FilterChipCustom(
                                selected = restoreInputMethod == 0,
                                onClick = {
                                    restoreInputMethod = 0
                                    parsedPreviewBackup = null
                                    parseError = null
                                },
                                label = "انتخاب فایل .json",
                                icon = Icons.Default.FolderOpen,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            FilterChipCustom(
                                selected = restoreInputMethod == 1,
                                onClick = {
                                    restoreInputMethod = 1
                                    parsedPreviewBackup = null
                                    parseError = null
                                },
                                label = "جای‌گذاری متن JSON",
                                icon = Icons.Default.ContentCopy,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        if (restoreInputMethod == 0) {
                            // File picker trigger
                            Card(
                                onClick = { filePickerLauncher.launch("*/*") },
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f)
                                ),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier
                                        .padding(16.dp)
                                        .fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.FolderOpen,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(32.dp)
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = pickedFileName ?: "لمس کنید تا فایل پشتیبان (.json) را انتخاب نمایید",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary,
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = if (pickedFileName != null) "فایل آماده اعتبارسنجی و بازیابی" else "پشتیبانی از فرمت‌های خروجی دستیار پرستاری",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        } else {
                            // Text input field for raw JSON
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "متن JSON نسخه پشتیبان:",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                OutlinedButton(
                                    onClick = {
                                        val clipText = clipboardManager.getText()?.text
                                        if (!clipText.isNullOrBlank()) {
                                            pastedRestoreJson = clipText
                                            try {
                                                val parsed = BackupManager.parseBackupJson(clipText)
                                                parsedPreviewBackup = parsed
                                                parseError = null
                                                Toast.makeText(context, "متن پشتیبان با موفقیت شناسایی شد.", Toast.LENGTH_SHORT).show()
                                            } catch (e: Exception) {
                                                parseError = "قالب JSON نامعتبر است: ${e.localizedMessage}"
                                                parsedPreviewBackup = null
                                            }
                                        } else {
                                            Toast.makeText(context, "حافظه کپی خالی است", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                ) {
                                    Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("جای‌گذاری", fontSize = 11.sp)
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            RawDataTextField(
                                value = pastedRestoreJson,
                                onValueChange = {
                                    pastedRestoreJson = it
                                    if (it.isNotBlank()) {
                                        try {
                                            val parsed = BackupManager.parseBackupJson(it)
                                            parsedPreviewBackup = parsed
                                            parseError = null
                                        } catch (e: Exception) {
                                            parseError = "قالب متنی نامعتبر است"
                                            parsedPreviewBackup = null
                                        }
                                    } else {
                                        parsedPreviewBackup = null
                                        parseError = null
                                    }
                                },
                                placeholderText = "متن JSON را اینجا وارد کنید...",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(130.dp),
                                shape = RoundedCornerShape(10.dp),
                                testTag = "backup_restore_paste_field"
                            )
                        }

                        // Error display
                        if (!parseError.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = parseError!!,
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        // Backup Inspection & Preview Card
                        parsedPreviewBackup?.let { backup ->
                            Spacer(modifier = Modifier.height(12.dp))

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f)
                                ),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Security,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.tertiary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "محتوای شناسایی‌شده در نسخه پشتیبان:",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = "• تاریخ خروجی نسخه: ${backup.exportedAt.ifBlank { "نامشخص" }}",
                                        fontSize = 11.sp
                                    )
                                    Text(
                                        text = "• تعداد پروتکل‌های دارویی: ${backup.drugs.size} مورد",
                                        fontSize = 11.sp
                                    )
                                    Text(
                                        text = "• تعداد گزارش‌های بالینی: ${backup.reports.size} مورد",
                                        fontSize = 11.sp
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    // Important safety callout
                                    Card(
                                        colors = CardDefaults.cardColors(
                                            containerColor = MaterialTheme.colorScheme.surface
                                        ),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(8.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Lock,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.error,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "قانون اصالت: گزارش‌های قفل‌شده (بیش از ۱۰ ساعت) بدون تغییر و فقط‌خواندنی بازیابی می‌شوند و گزارش‌های قفل‌شده فعلی پایگاه داده بازنویسی نخواهند شد.",
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                lineHeight = 15.sp
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Action Button: Restore
                            Button(
                                onClick = {
                                    val contentToRestore = if (restoreInputMethod == 0) pickedFileJson else pastedRestoreJson
                                    if (contentToRestore.isNullOrBlank()) return@Button

                                    isRestoring = true
                                    scope.launch {
                                        try {
                                            val result = BackupManager.restoreDatabaseFromJson(context, contentToRestore)
                                            isRestoring = false
                                            onRestoreCompleted(result)
                                            Toast.makeText(
                                                context,
                                                "بازیابی کامل شد: ${result.drugsCount} دارو، ${result.reportsCount} گزارش (${result.lockedReportsPreserved} گزارش قفل‌شده)",
                                                Toast.LENGTH_LONG
                                            ).show()
                                            onDismiss()
                                        } catch (e: Exception) {
                                            isRestoring = false
                                            Toast.makeText(context, "خطا در بازیابی: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                                        }
                                    }
                                },
                                enabled = !isRestoring,
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                ),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                if (isRestoring) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(20.dp),
                                        color = Color.White,
                                        strokeWidth = 2.dp
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("در حال بازیابی اطلاعات...")
                                } else {
                                    Icon(imageVector = Icons.Default.Restore, contentDescription = null)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("تأیید و اجرای بازیابی پایگاه داده", fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Bottom Cancel Button
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        OutlinedButton(onClick = onDismiss) {
                            Text("بستن")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterChipCustom(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        border = BorderStroke(
            1.dp,
            if (selected) MaterialTheme.colorScheme.primary else Color.Transparent
        ),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
