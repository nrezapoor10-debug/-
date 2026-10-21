package com.example.ui.medications.components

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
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
import com.example.data.parser.DrugDataParser
import com.example.ui.components.RawDataTextField

@Composable
fun ImportFileDialog(
    onImport: (content: String, replaceExisting: Boolean) -> Int,
    onAddPdfReference: (Uri) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0: File Picker, 1: Paste Data
    var pastedContent by remember { mutableStateOf("") }
    var selectedFileName by remember { mutableStateOf<String?>(null) }
    var selectedFileContent by remember { mutableStateOf<String?>(null) }
    var selectedFileUri by remember { mutableStateOf<Uri?>(null) }
    var isPdfFile by remember { mutableStateOf(false) }
    var replaceExisting by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            try {
                var fileName = "فایل پروتکل انتخابی"
                val mimeType = context.contentResolver.getType(it) ?: ""
                
                if (uri.scheme == "content") {
                    val cursor = context.contentResolver.query(uri, null, null, null, null)
                    cursor?.use { c ->
                        if (c.moveToFirst()) {
                            val nameIndex = c.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                            if (nameIndex != -1) fileName = c.getString(nameIndex)
                        }
                    }
                }

                selectedFileName = fileName
                selectedFileUri = it

                // Detect if PDF file first!
                val lowerName = fileName.lowercase()
                if (lowerName.endsWith(".pdf") || mimeType.contains("pdf")) {
                    isPdfFile = true
                    selectedFileContent = null
                    Toast.makeText(context, "فایل PDF شناسایی شد.", Toast.LENGTH_SHORT).show()
                    return@rememberLauncherForActivityResult
                }

                isPdfFile = false

                // Safe text stream reading for CSV / JSON
                val content = context.contentResolver.openInputStream(it)?.use { stream ->
                    val bytes = stream.readBytes()
                    // Detect binary or PDF magic header (%PDF)
                    if (bytes.size >= 4 && bytes[0] == 0x25.toByte() && bytes[1] == 0x50.toByte() &&
                        bytes[2] == 0x44.toByte() && bytes[3] == 0x46.toByte()
                    ) {
                        isPdfFile = true
                        null
                    } else if (bytes.contains(0.toByte())) {
                        // Contains binary null bytes - not CSV or JSON
                        Toast.makeText(context, "فایل انتخابی یک فایل متنی معتبر (CSV یا JSON) نیست.", Toast.LENGTH_LONG).show()
                        null
                    } else {
                        String(bytes, Charsets.UTF_8)
                    }
                }

                if (isPdfFile) {
                    Toast.makeText(context, "فایل PDF شناسایی شد.", Toast.LENGTH_SHORT).show()
                } else if (!content.isNullOrBlank()) {
                    selectedFileContent = content
                    Toast.makeText(context, "فایل بارگذاری شد: $fileName", Toast.LENGTH_SHORT).show()
                } else {
                    selectedFileContent = null
                }
            } catch (e: Exception) {
                Toast.makeText(context, "خطا در خواندن فایل: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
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
                Column(modifier = Modifier.padding(16.dp)) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.FileUpload,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(start = 6.dp)
                            )
                            Text(
                                text = "ورود داده‌های پروتکل دارویی",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "بستن")
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Navigation Tabs between File Picker and Paste Data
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
                                            imageVector = Icons.Default.FolderOpen,
                                            contentDescription = null,
                                            modifier = Modifier.padding(start = 4.dp)
                                        )
                                        Text("انتخاب فایل", fontWeight = FontWeight.Bold)
                                    }
                                }
                            )
                            Tab(
                                selected = selectedTab == 1,
                                onClick = { selectedTab = 1 },
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Assignment,
                                            contentDescription = null,
                                            modifier = Modifier.padding(start = 4.dp)
                                        )
                                        Text("جای‌گذاری متن", fontWeight = FontWeight.Bold)
                                    }
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // TAB 0: FILE PICKER SCREEN
                    if (selectedTab == 0) {
                        Column {
                            Text(
                                text = "یک فایل CSV یا JSON پروتکل‌های دارویی، یا فایل PDF مرجع را از حافظه انتخاب کنید.",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Card(
                                onClick = { filePickerLauncher.launch("*/*") },
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                                ),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier
                                        .padding(20.dp)
                                        .fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = if (isPdfFile) Icons.Default.PictureAsPdf else Icons.Default.FolderOpen,
                                        contentDescription = null,
                                        tint = if (isPdfFile) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(bottom = 6.dp)
                                    )
                                    Text(
                                        text = selectedFileName ?: "لمس کنید تا فایل را از حافظه انتخاب کنید",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary,
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = if (isPdfFile) "فایل PDF شناسایی شد (قابل افزودن به اسناد مرجع)"
                                        else if (selectedFileName != null) "فایل متنی آماده پردازش"
                                        else "پشتیبانی از فایل‌های .csv و .json و PDF",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            // If PDF is selected, route cleanly to Reference Documents handler!
                            if (isPdfFile && selectedFileUri != null) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f)
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary)
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.Warning,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.tertiary,
                                                modifier = Modifier.padding(start = 6.dp)
                                            )
                                            Text(
                                                text = "توجه درباره فایل PDF:",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                color = MaterialTheme.colorScheme.onTertiaryContainer
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "فایل‌های PDF به صورت خودکار به عنوان جدول محاسباتی پردازش نمی‌شوند، اما می‌توانید آن را در بخش «اسناد مرجع بالینی» ذخیره و مطالعه کنید.",
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                                            lineHeight = 18.sp
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                        Button(
                                            onClick = {
                                                selectedFileUri?.let { uri ->
                                                    onAddPdfReference(uri)
                                                    Toast.makeText(context, "سند PDF به اسناد مرجع اضافه شد.", Toast.LENGTH_SHORT).show()
                                                    onDismiss()
                                                }
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Icon(imageVector = Icons.Default.PictureAsPdf, contentDescription = null)
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("ذخیره در «اسناد مرجع بالینی (PDF)»", fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }

                            if (!isPdfFile && selectedFileContent != null) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "پیش‌نمایش فایل متنی:",
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 12.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                RawDataTextField(
                                    value = selectedFileContent!!,
                                    onValueChange = {},
                                    readOnly = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(130.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    testTag = "medications_file_preview_field"
                                )
                            }
                        }
                    }

                    // TAB 1: PASTE DATA SCREEN
                    if (selectedTab == 1) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "متن خام CSV یا JSON را مستقیماً وارد کنید:",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                OutlinedButton(
                                    onClick = {
                                        val clipText = clipboardManager.getText()?.text
                                        if (!clipText.isNullOrBlank()) {
                                            pastedContent = clipText
                                            Toast.makeText(context, "متن از حافظه جای‌گذاری شد!", Toast.LENGTH_SHORT).show()
                                        } else {
                                            Toast.makeText(context, "حافظه کپی خالی است", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                ) {
                                    Icon(imageVector = Icons.Default.Assignment, contentDescription = null)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("جای‌گذاری", fontSize = 11.sp)
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            RawDataTextField(
                                value = pastedContent,
                                onValueChange = { pastedContent = it },
                                placeholderText = "متن raw فایل CSV یا JSON را اینجا وارد کنید...",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp),
                                shape = RoundedCornerShape(10.dp),
                                testTag = "medications_paste_data_field"
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        pastedContent = DrugDataParser.exportToCsv(DrugDataParser.getDefaultSeedDrugs())
                                    }
                                ) {
                                    Text("بارگذاری نمونه CSV", fontSize = 11.sp)
                                }

                                OutlinedButton(
                                    onClick = {
                                        pastedContent = DrugDataParser.exportToJson(DrugDataParser.getDefaultSeedDrugs())
                                    }
                                ) {
                                    Text("بارگذاری نمونه JSON", fontSize = 11.sp)
                                }
                            }
                        }
                    }

                    if (!isPdfFile) {
                        Spacer(modifier = Modifier.height(8.dp))

                        // Database Replace Checkbox
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = replaceExisting,
                                onCheckedChange = { replaceExisting = it }
                            )
                            Text(
                                text = "جایگزینی کامل داروها و پاکسازی موارد قبلی پایگاه داده",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Bottom Action Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        OutlinedButton(onClick = onDismiss) {
                            Text("انصراف")
                        }

                        if (!isPdfFile) {
                            Spacer(modifier = Modifier.width(8.dp))

                            Button(
                                onClick = {
                                    val contentToParse = if (selectedTab == 0) selectedFileContent else pastedContent
                                    if (contentToParse.isNullOrBlank()) {
                                        val msg = if (selectedTab == 0) "لطفاً ابتدا یک فایل معتبر انتخاب کنید" else "لطفاً متن CSV یا JSON را وارد کنید"
                                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                        return@Button
                                    }

                                    val count = onImport(contentToParse, replaceExisting)
                                    if (count > 0) {
                                        Toast.makeText(context, "$count پروتکل دارویی با موفقیت وارد شد!", Toast.LENGTH_SHORT).show()
                                        onDismiss()
                                    } else {
                                        Toast.makeText(context, "خطا در پردازش داده‌ها. لطفاً فرمت CSV/JSON را بررسی کنید.", Toast.LENGTH_LONG).show()
                                    }
                                }
                            ) {
                                Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (selectedTab == 0) "پردازش و بارگذاری فایل" else "پردازش متن وارد شده")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ExportFileDialog(
    exportContent: String,
    onDismiss: () -> Unit
) {
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Dialog(onDismissRequest = onDismiss) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .padding(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.FileDownload,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(start = 6.dp)
                            )
                            Text(
                                text = "خروجی داده‌های پروتکل دارویی",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "بستن")
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    RawDataTextField(
                        value = exportContent,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp),
                        shape = RoundedCornerShape(10.dp),
                        testTag = "medications_export_content_field"
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Button(onClick = {
                            clipboardManager.setText(AnnotatedString(exportContent))
                            Toast.makeText(context, "اطلاعات پروتکل‌ها در حافظه کپی شد!", Toast.LENGTH_SHORT).show()
                        }) {
                            Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("کپی در حافظه")
                        }
                    }
                }
            }
        }
    }
}
