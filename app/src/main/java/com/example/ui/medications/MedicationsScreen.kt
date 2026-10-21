package com.example.ui.medications

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.material.icons.filled.MedicalServices
import com.example.data.model.Drug
import com.example.ui.medications.components.AddEditDrugDialog
import com.example.ui.medications.components.ClinicalReferenceTablesDialog
import com.example.ui.medications.components.DrugCard
import com.example.ui.medications.components.DrugInfoDialog
import com.example.ui.medications.components.ExportFileDialog
import com.example.ui.medications.components.ImportFileDialog
import com.example.ui.medications.components.ReferenceDocCard
import com.example.ui.medications.components.ReferenceDocViewerDialog
import com.example.ui.medications.components.RenameDocDialog
import com.example.ui.medications.components.VerificationHeaderCard
import androidx.compose.ui.platform.testTag

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MedicationsScreen(
    viewModel: MedicationsViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedMainTab by remember { mutableIntStateOf(0) } // 0: Drug Information Bank, 1: Reference PDFs
    var isReferenceTablesOpen by remember { mutableStateOf(false) }

    val allDrugs by viewModel.allDrugs.collectAsStateWithLifecycle()
    val filteredDrugs by viewModel.filteredDrugs.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedFilter by viewModel.selectedClinicalFilter.collectAsStateWithLifecycle()
    val fileMetadata by viewModel.fileMetadata.collectAsStateWithLifecycle()

    val referenceDocs by viewModel.referenceDocs.collectAsStateWithLifecycle()
    val selectedDocForViewing by viewModel.selectedDocForViewing.collectAsStateWithLifecycle()
    val docToRename by viewModel.docToRename.collectAsStateWithLifecycle()

    val selectedDrug by viewModel.selectedDrug.collectAsStateWithLifecycle()

    val isImportOpen by viewModel.isImportDialogOpen.collectAsStateWithLifecycle()
    val isExportOpen by viewModel.isExportDialogOpen.collectAsStateWithLifecycle()
    val exportContent by viewModel.exportContent.collectAsStateWithLifecycle()
    val isAddEditOpen by viewModel.isAddEditOpen.collectAsStateWithLifecycle()
    val drugToEdit by viewModel.drugToEdit.collectAsStateWithLifecycle()
    val allReports by viewModel.allReports.collectAsStateWithLifecycle()
    val errorMessage by viewModel.errorMessage.collectAsStateWithLifecycle()
    var isBackupRestoreOpen by remember { mutableStateOf(false) }

    val pdfPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            viewModel.addReferenceDocFromUri(it) { doc ->
                if (doc != null) {
                    Toast.makeText(context, "سند PDF «${doc.title}» اضافه شد.", Toast.LENGTH_SHORT).show()
                    selectedMainTab = 1
                }
            }
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = "دستیار پرستاری - بخش داروها",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = "بانک اطلاعات داروها، رفرنس‌های بالینی و اسناد مرجع",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = { isReferenceTablesOpen = true }) {
                            Icon(
                                imageVector = Icons.Default.TableChart,
                                contentDescription = "جدول مرجع تبدیل واحدها و الکترولیت‌ها",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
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
                                contentDescription = "ورود فایل / جای‌گذاری داده",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(onClick = { viewModel.openExportDialog(formatCsv = true) }) {
                            Icon(
                                imageVector = Icons.Default.FileDownload,
                                contentDescription = "خروجی CSV",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(onClick = { viewModel.resetToDefaults() }) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "بازنشانی پروتکل‌ها",
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            },
            floatingActionButton = {
                if (selectedMainTab == 0) {
                    FloatingActionButton(
                        onClick = { viewModel.openAddDrugDialog(null) },
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "افزودن داروی جدید")
                    }
                } else {
                    FloatingActionButton(
                        onClick = { pdfPickerLauncher.launch("application/pdf") },
                        containerColor = MaterialTheme.colorScheme.tertiary,
                        contentColor = MaterialTheme.colorScheme.onTertiary
                    ) {
                        Icon(imageVector = Icons.Default.PictureAsPdf, contentDescription = "بارگذاری PDF جدید")
                    }
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(6.dp))

                // Main Navigation Tabs (Drug Information Bank vs Reference Documents)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TabRow(
                        selectedTabIndex = selectedMainTab,
                        containerColor = Color.Transparent
                    ) {
                        Tab(
                            selected = selectedMainTab == 0,
                            onClick = { selectedMainTab = 0 },
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.MedicalServices,
                                        contentDescription = null,
                                        modifier = Modifier.padding(start = 4.dp)
                                    )
                                    Text("اطلاعات و راهنمای داروها", fontWeight = FontWeight.Bold)
                                }
                            }
                        )
                        Tab(
                            selected = selectedMainTab == 1,
                            onClick = { selectedMainTab = 1 },
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.PictureAsPdf,
                                        contentDescription = null,
                                        modifier = Modifier.padding(start = 4.dp)
                                    )
                                    Text("اسناد مرجع بالینی (PDF)", fontWeight = FontWeight.Bold)
                                }
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // TAB 0: PROTOCOLS & DOSE CALCULATOR
                if (selectedMainTab == 0) {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(top = 10.dp, bottom = 96.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // 1. Validation Header Card (compact, 1-2 lines)
                        item(key = "header_validation") {
                            VerificationHeaderCard(
                                fileMetadata = fileMetadata,
                                totalDrugsCount = allDrugs.size
                            )
                        }

                        // Search Field
                        item(key = "header_search") {
                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = { viewModel.onSearchQueryChange(it) },
                                placeholder = { Text("جستجوی نام دارو، نام ژنریک، نام تجاری...") },
                                leadingIcon = {
                                    Icon(imageVector = Icons.Default.Search, contentDescription = "جستجو")
                                },
                                trailingIcon = {
                                    if (searchQuery.isNotBlank()) {
                                        IconButton(onClick = { viewModel.onSearchQueryChange("") }) {
                                            Icon(imageVector = Icons.Default.Close, contentDescription = "پاک کردن جستجو")
                                        }
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("medications_search_field"),
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp)
                            )
                        }

                        // 4. Status line
                        item(key = "header_status") {
                            Text(
                                text = "${allDrugs.size} دارو بارگذاری شده — ${filteredDrugs.size} نتیجه",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 4.dp)
                                    .testTag("medications_status_line")
                            )
                        }

                        // Error Banner if present
                        if (errorMessage != null) {
                            item(key = "header_error") {
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("medications_error_banner"),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.errorContainer
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Warning,
                                            contentDescription = "خطا",
                                            tint = MaterialTheme.colorScheme.error,
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = errorMessage ?: "",
                                            color = MaterialTheme.colorScheme.onErrorContainer,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium,
                                            modifier = Modifier.weight(1f)
                                        )
                                        IconButton(onClick = { viewModel.clearErrorMessage() }) {
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = "بستن",
                                                tint = MaterialTheme.colorScheme.onErrorContainer
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // 5. Filter chips
                        item(key = "header_chips") {
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                contentPadding = PaddingValues(vertical = 2.dp)
                            ) {
                                item {
                                    FilterChip(
                                        selected = selectedFilter == null,
                                        onClick = { viewModel.onClinicalFilterSelect(null) },
                                        label = { Text("همه (${allDrugs.size})", fontWeight = FontWeight.SemiBold) }
                                    )
                                }

                                item {
                                    FilterChip(
                                        selected = false,
                                        onClick = { isReferenceTablesOpen = true },
                                        label = { Text("جدول مرجع (واحدها و الکترولیت‌ها)", fontWeight = FontWeight.Bold) },
                                        colors = androidx.compose.material3.FilterChipDefaults.filterChipColors(
                                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                        )
                                    )
                                }

                                items(MedicationsViewModel.DrugClinicalFilter.entries) { filter ->
                                    FilterChip(
                                        selected = selectedFilter == filter,
                                        onClick = { viewModel.onClinicalFilterSelect(filter) },
                                        label = { Text(filter.label, fontWeight = if (selectedFilter == filter) FontWeight.Bold else FontWeight.Normal) }
                                    )
                                }
                            }
                        }

                        // 6. Results or empty states
                        if (allDrugs.isEmpty()) {
                            item(key = "empty_database") {
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 12.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                    ),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(24.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.FilterList,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier
                                                .size(48.dp)
                                                .padding(bottom = 12.dp)
                                        )
                                        Text(
                                            text = "هیچ دارویی در برنامه نیست",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = "بانک اطلاعات دارویی خالی است. می‌توانید فایل داروها را بارگذاری کنید یا اطلاعات پیش‌فرض برنامه را بازگردانی نمایید.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            textAlign = TextAlign.Center,
                                            lineHeight = 20.sp
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Column(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalArrangement = Arrangement.spacedBy(10.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Button(
                                                onClick = { viewModel.openImportDialog() },
                                                modifier = Modifier.fillMaxWidth(0.9f)
                                            ) {
                                                Icon(imageVector = Icons.Default.FileUpload, contentDescription = null)
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text("بارگذاری فایل داروها")
                                            }
                                            OutlinedButton(
                                                onClick = { viewModel.resetToDefaults() },
                                                modifier = Modifier.fillMaxWidth(0.9f)
                                            ) {
                                                Icon(imageVector = Icons.Default.Refresh, contentDescription = null)
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text("بازگردانی داروهای پیش‌فرض")
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (filteredDrugs.isEmpty()) {
                            item(key = "empty_search") {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 32.dp, horizontal = 16.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Search,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.outline,
                                        modifier = Modifier
                                            .size(44.dp)
                                            .padding(bottom = 12.dp)
                                    )
                                    Text(
                                        text = if (searchQuery.isNotBlank())
                                            "دارویی با این نام پیدا نشد"
                                        else
                                            "دارویی با این روش محاسبه یافت نشد.",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = if (searchQuery.isNotBlank())
                                            "لطفاً املای نام دارو، نام ژنریک یا نام تجاری را بررسی نمایید یا فیلتر را پاک کنید."
                                        else
                                            "فیلتر روش محاسبه را تغییر دهید یا دکمه «همه» را انتخاب نمایید.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.outline,
                                        textAlign = TextAlign.Center,
                                        lineHeight = 18.sp
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    if (searchQuery.isNotBlank()) {
                                        OutlinedButton(onClick = { viewModel.onSearchQueryChange("") }) {
                                            Icon(imageVector = Icons.Default.Close, contentDescription = null)
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("پاک کردن جستجو")
                                        }
                                    } else if (selectedFilter != null) {
                                        OutlinedButton(onClick = { viewModel.onClinicalFilterSelect(null) }) {
                                            Text("نمایش همه داروها")
                                        }
                                    }
                                }
                            }
                        } else {
                            items(filteredDrugs, key = { it.id }) { drug ->
                                DrugCard(
                                    drug = drug,
                                    onClick = { viewModel.selectDrug(drug) }
                                )
                            }
                        }
                    }
                }

                // TAB 1: CLINICAL REFERENCE PDF DOCUMENTS
                if (selectedMainTab == 1) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f)
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PictureAsPdf,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                                Text(
                                    text = "اسناد مرجع PDF صرفاً جهت مطالعه و راهنمایی بالینی هستند و داده‌های آن‌ها خودکار وارد جدول پروتکل‌ها نمی‌شود. برای ثبت دوز جدید از فرم دستی استفاده نمایید.",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    lineHeight = 18.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "فایل‌های مرجع PDF (${referenceDocs.size})",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Button(
                                onClick = { pdfPickerLauncher.launch("application/pdf") },
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(imageVector = Icons.Default.Add, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("بارگذاری PDF جدید")
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        if (referenceDocs.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .weight(1f),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(
                                        imageVector = Icons.Default.PictureAsPdf,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.outline,
                                        modifier = Modifier.padding(bottom = 12.dp)
                                    )
                                    Text(
                                        text = "هیچ سند مرجع PDF بارگذاری نشده است.",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Button(onClick = { pdfPickerLauncher.launch("application/pdf") }) {
                                        Text("بارگذاری اولین سند PDF")
                                    }
                                }
                            }
                        } else {
                            LazyColumn(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                                contentPadding = PaddingValues(bottom = 80.dp)
                            ) {
                                items(referenceDocs, key = { it.id }) { doc ->
                                    ReferenceDocCard(
                                        doc = doc,
                                        onView = { viewModel.selectDocForViewing(doc) },
                                        onRename = { viewModel.openRenameDocDialog(doc) },
                                        onDelete = { viewModel.deleteReferenceDoc(doc) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Clinical Drug Information & Reference Dialog
    selectedDrug?.let { drug ->
        DrugInfoDialog(
            drug = drug,
            onEditDrug = { viewModel.openAddDrugDialog(drug) },
            onDeleteDrug = { viewModel.deleteDrug(drug) },
            onDismiss = { viewModel.selectDrug(null) }
        )
    }

    // File Import / Paste Data Dialog
    if (isImportOpen) {
        ImportFileDialog(
            onImport = viewModel::importFileContent,
            onAddPdfReference = { uri ->
                viewModel.addReferenceDocFromUri(uri) {
                    selectedMainTab = 1
                }
            },
            onDismiss = viewModel::closeImportDialog
        )
    }

    // Export Dialog
    if (isExportOpen) {
        ExportFileDialog(
            exportContent = exportContent,
            onDismiss = viewModel::closeExportDialog
        )
    }

    // Add / Edit Drug Dialog
    if (isAddEditOpen) {
        AddEditDrugDialog(
            drug = drugToEdit,
            onSave = viewModel::saveDrug,
            onDismiss = viewModel::closeAddEditDialog
        )
    }

    // Reference PDF Viewer Dialog
    selectedDocForViewing?.let { doc ->
        ReferenceDocViewerDialog(
            doc = doc,
            onRename = { viewModel.openRenameDocDialog(doc) },
            onDelete = { viewModel.deleteReferenceDoc(doc) },
            onDismiss = { viewModel.selectDocForViewing(null) }
        )
    }

    // Rename Reference Document Dialog
    docToRename?.let { doc ->
        RenameDocDialog(
            currentTitle = doc.title,
            onConfirm = { newTitle -> viewModel.renameReferenceDoc(doc, newTitle) },
            onDismiss = { viewModel.closeRenameDocDialog() }
        )
    }

    // Static Reference Tables Dialog (Unit conversions and Electrolyte valences)
    if (isReferenceTablesOpen) {
        ClinicalReferenceTablesDialog(
            onDismiss = { isReferenceTablesOpen = false }
        )
    }

    // Local Backup & Restore Dialog
    if (isBackupRestoreOpen) {
        com.example.ui.backup.BackupRestoreDialog(
            drugs = allDrugs,
            reports = allReports,
            onRestoreCompleted = {
                // UI automatically reflects updated StateFlows
            },
            onDismiss = { isBackupRestoreOpen = false }
        )
    }
}
