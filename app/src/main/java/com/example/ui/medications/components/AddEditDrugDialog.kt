package com.example.ui.medications.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.Drug

@Composable
fun AddEditDrugDialog(
    drug: Drug?,
    onSave: (Drug) -> Unit,
    onDismiss: () -> Unit
) {
    var drugName by remember { mutableStateOf(drug?.drugName ?: "") }
    var genericNameEn by remember { mutableStateOf(drug?.genericNameEn ?: "") }
    var tradeNames by remember { mutableStateOf(drug?.tradeNames ?: "") }
    var pharmClass by remember { mutableStateOf(drug?.pharmClass ?: "") }
    var therapeuticClass by remember { mutableStateOf(drug?.therapeuticClass ?: "") }
    var pregnancyCategory by remember { mutableStateOf(drug?.pregnancyCategory ?: "") }
    var availableForms by remember { mutableStateOf(drug?.availableForms ?: "") }

    var indications by remember { mutableStateOf(drug?.indications ?: "") }
    var sideEffects by remember { mutableStateOf(drug?.sideEffects ?: "") }
    var drugInteractions by remember { mutableStateOf(drug?.drugInteractions ?: "") }
    var contraindications by remember { mutableStateOf(drug?.contraindications ?: "") }
    var precautions by remember { mutableStateOf(drug?.precautions ?: "") }
    var antidote by remember { mutableStateOf(drug?.antidote ?: "") }
    var nursingConsiderations by remember { mutableStateOf(drug?.nursingConsiderations ?: "") }

    var isHighRisk by remember { mutableStateOf(drug?.isHighRisk ?: false) }
    var needsHumanReview by remember { mutableStateOf(drug?.needsHumanReview ?: false) }

    var verifiedBy by remember { mutableStateOf(drug?.verifiedBy ?: "") }
    var approvalDate by remember { mutableStateOf(drug?.approvalDate ?: "") }
    var source by remember { mutableStateOf(drug?.source ?: "کتاب مرجع داروهای ژنریک") }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Dialog(onDismissRequest = onDismiss) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .padding(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (drug == null) "افزودن اطلاعات دارویی جدید" else "ویرایش اطلاعات دارویی",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        IconButton(onClick = onDismiss) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "بستن")
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Persian & English Names
                    OutlinedTextField(
                        value = drugName,
                        onValueChange = { drugName = it },
                        label = { Text("نام فارسی دارو *") },
                        placeholder = { Text("مثلاً: استامینوفن") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = genericNameEn,
                        onValueChange = { genericNameEn = it },
                        label = { Text("نام ژنریک انگلیسی") },
                        placeholder = { Text("مثلاً: Acetaminophen") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = tradeNames,
                        onValueChange = { tradeNames = it },
                        label = { Text("نام‌های تجاری") },
                        placeholder = { Text("مثلاً: Tylenol, Panadol, Apotel") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = pharmClass,
                            onValueChange = { pharmClass = it },
                            label = { Text("دسته فارماکولوژیک") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = pregnancyCategory,
                            onValueChange = { pregnancyCategory = it },
                            label = { Text("رده بارداری (FDA)") },
                            placeholder = { Text("A, B, C, D, X") },
                            modifier = Modifier.weight(0.7f),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = availableForms,
                        onValueChange = { availableForms = it },
                        label = { Text("اشکال دارویی موجود") },
                        placeholder = { Text("قرص 500mg، آمپول 1g/100ml، شیاف") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Clinical Information
                    OutlinedTextField(
                        value = indications,
                        onValueChange = { indications = it },
                        label = { Text("اندیکاسیون‌ها و موارد مصرف") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = sideEffects,
                        onValueChange = { sideEffects = it },
                        label = { Text("عوارض جانبی شایع و مهم") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = drugInteractions,
                        onValueChange = { drugInteractions = it },
                        label = { Text("تداخلات دارویی مهم") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = contraindications,
                        onValueChange = { contraindications = it },
                        label = { Text("موارد منع مصرف") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = precautions,
                        onValueChange = { precautions = it },
                        label = { Text("موارد احتیاط") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = antidote,
                        onValueChange = { antidote = it },
                        label = { Text("پادزهر (آنتی‌دوت)") },
                        placeholder = { Text("در صورت وجود پادزهر اختصاصی") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = nursingConsiderations,
                        onValueChange = { nursingConsiderations = it },
                        label = { Text("نکات مراقبت و پایش پرستاری") },
                        placeholder = { Text("سرعت تزریق، مانیتورینگ علائم حیاتی، پایش آزمایشگاهی") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // High Risk Flag Card
                    Card(
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isHighRisk) MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.4f)
                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                        ),
                        border = if (isHighRisk) BorderStroke(1.dp, MaterialTheme.colorScheme.error) else null,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { isHighRisk = !isHighRisk }
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isHighRisk,
                                onCheckedChange = { isHighRisk = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = MaterialTheme.colorScheme.error
                                )
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Shield,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "داروی پرخطر (High-Alert Medication)",
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.error,
                                        fontSize = 12.sp
                                    )
                                }
                                Text(
                                    text = "نیازمند تأیید دو نفره (Double-Check) قبل از آماده‌سازی و تجویز",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Needs Review Flag Card
                    Card(
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (needsHumanReview) MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f)
                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                        ),
                        border = if (needsHumanReview) BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary) else null,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { needsHumanReview = !needsHumanReview }
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = needsHumanReview,
                                onCheckedChange = { needsHumanReview = it }
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "نیازمند بازبینی بالینی",
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.tertiary,
                                        fontSize = 12.sp
                                    )
                                }
                                Text(
                                    text = "جهت علامت‌گذاری داروهایی که نیاز به بررسی مجدد دارند",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = source,
                        onValueChange = { source = it },
                        label = { Text("منبع یا مرجع دارویی") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        OutlinedButton(onClick = onDismiss) {
                            Text("انصراف")
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = {
                                if (drugName.isNotBlank()) {
                                    val savedDrug = Drug(
                                        id = drug?.id ?: 0,
                                        drugName = drugName.trim(),
                                        calculationMethod = drug?.calculationMethod ?: "fixed",
                                        doseValue = drug?.doseValue ?: 0.0,
                                        concentrationMgMl = drug?.concentrationMgMl,
                                        maxSafeDose = drug?.maxSafeDose,
                                        adultDoseDisplay = drug?.adultDoseDisplay ?: "",
                                        indications = indications.trim(),
                                        contraindications = contraindications.trim(),
                                        antidote = antidote.trim(),
                                        drugInteractions = drugInteractions.trim(),
                                        verifiedBy = verifiedBy.trim(),
                                        approvalDate = approvalDate.trim(),
                                        fileLastUpdated = drug?.fileLastUpdated ?: "",
                                        drugClass = drug?.drugClass,
                                        mmeFactor = drug?.mmeFactor,
                                        isHighRisk = isHighRisk,
                                        renalAdjustmentsJson = drug?.renalAdjustmentsJson,
                                        genericNameEn = genericNameEn.trim(),
                                        tradeNames = tradeNames.trim(),
                                        pharmClass = pharmClass.trim(),
                                        therapeuticClass = therapeuticClass.trim(),
                                        pregnancyCategory = pregnancyCategory.trim(),
                                        availableForms = availableForms.trim(),
                                        precautions = precautions.trim(),
                                        sideEffects = sideEffects.trim(),
                                        nursingConsiderations = nursingConsiderations.trim(),
                                        source = source.trim(),
                                        needsHumanReview = needsHumanReview
                                    )
                                    onSave(savedDrug)
                                }
                            }
                        ) {
                            Text("ذخیره اطلاعات دارویی")
                        }
                    }
                }
            }
        }
    }
}
