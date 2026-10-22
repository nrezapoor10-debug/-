package com.example.ui.medications.components

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.Drug

fun shareDrugInfo(context: Context, drug: Drug) {
    val textToShare = buildString {
        append("💊 راهنمای بالینی و دارویی — دستیار بالینی و پرستاری\n")
        append("━━━━━━━━━━━━━━━━━━━━\n")
        append("🔹 نام دارو: ${drug.drugName}")
        if (drug.genericNameEn.isNotBlank()) {
            append(" (${drug.genericNameEn})")
        }
        append("\n")

        if (drug.tradeNames.isNotBlank()) {
            append("🏷 نام‌های تجاری: ${drug.tradeNames}\n")
        }
        if (drug.therapeuticClass.isNotBlank() || drug.pharmClass.isNotBlank()) {
            append("📂 دسته‌بندی: ${listOf(drug.pharmClass, drug.therapeuticClass).filter { it.isNotBlank() }.joinToString(" | ")}\n")
        }
        if (drug.availableForms.isNotBlank()) {
            append("📦 اشکال دارویی: ${drug.availableForms}\n")
        }
        if (drug.pregnancyCategory.isNotBlank()) {
            append("🤰 رده بارداری: ${drug.pregnancyCategory}\n")
        }
        if (drug.isHighRisk) {
            append("⚠ داروی پرخطر (High-Alert) — نیاز به تأیید دو نفره\n")
        }

        if (drug.indications.isNotBlank()) {
            append("\n📋 اندیکاسیون‌ها و موارد مصرف:\n${drug.indications}\n")
        }
        if (drug.sideEffects.isNotBlank()) {
            append("\n⚡ عوارض جانبی شایع و مهم:\n${drug.sideEffects}\n")
        }
        if (drug.drugInteractions.isNotBlank()) {
            append("\n🔄 تداخلات دارویی:\n${drug.drugInteractions}\n")
        }
        if (drug.contraindications.isNotBlank()) {
            append("\n⛔ موارد منع مصرف:\n${drug.contraindications}\n")
        }
        if (drug.precautions.isNotBlank()) {
            append("\n🛡 موارد احتیاط و هشدارها:\n${drug.precautions}\n")
        }
        if (drug.antidote.isNotBlank()) {
            append("\n🧪 پادزهر / آنتی‌دوت: ${drug.antidote}\n")
        }
        if (drug.nursingConsiderations.isNotBlank()) {
            append("\n🩺 مراقبت‌های پرستاری و بالینی:\n${drug.nursingConsiderations}\n")
        }
    }

    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "اطلاعات داروی ${drug.drugName}")
        putExtra(Intent.EXTRA_TEXT, textToShare)
    }
    val chooser = Intent.createChooser(sendIntent, "اشتراک‌گذاری اطلاعات دارو")
    chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(chooser)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DrugInfoDialog(
    drug: Drug,
    onEditDrug: () -> Unit,
    onDeleteDrug: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Dialog(
            onDismissRequest = onDismiss,
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .fillMaxHeight(0.92f),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = drug.drugName,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (drug.genericNameEn.isNotBlank()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = drug.genericNameEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.outline
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (drug.isHighRisk) {
                                    HighRiskBadge()
                                }
                                if (drug.needsHumanReview) {
                                    NeedsReviewBadge()
                                }
                                if (drug.pregnancyCategory.isNotBlank()) {
                                    PregnancyCategoryBadge(category = drug.pregnancyCategory)
                                }
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { shareDrugInfo(context, drug) }) {
                                Icon(
                                    imageVector = Icons.Default.Share,
                                    contentDescription = "اشتراک‌گذاری اطلاعات دارو",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                            IconButton(onClick = onEditDrug) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "ویرایش دارو",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            IconButton(onClick = onDismiss) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "بستن",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                    // Scrollable Clinical Content
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // High Alert Warning Banner
                        if (drug.isHighRisk) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF2F2)),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.5.dp, Color(0xFFEF4444))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = "داروی پرخطر",
                                        tint = Color(0xFFDC2626),
                                        modifier = Modifier
                                            .size(28.dp)
                                            .padding(start = 8.dp)
                                    )
                                    Column {
                                        Text(
                                            text = "⚠ داروی پرخطر (High-Alert Medication)",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp,
                                            color = Color(0xFFB91C1C)
                                        )
                                        Text(
                                            text = "نیاز به تأیید دو نفره (Dual Sign-off) و دقت مضاعف در بررسی بیمار قبل و حین تجویز.",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Normal,
                                            color = Color(0xFF991B1B)
                                        )
                                    }
                                }
                            }
                        }

                        // Needs Review Banner
                        if (drug.needsHumanReview) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7)),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, Color(0xFFF59E0B))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = null,
                                        tint = Color(0xFFB45309),
                                        modifier = Modifier
                                            .size(20.dp)
                                            .padding(start = 6.dp)
                                    )
                                    Text(
                                        text = "نیاز به بررسی بالینی: برخی پارامترها نیازمند تطبیق مستقیم با کاردکس و دستور کتبی پزشک هستند.",
                                        fontSize = 11.sp,
                                        color = Color(0xFF92400E)
                                    )
                                }
                            }
                        }

                        // Nursing Considerations Card (Prominent Highlight)
                        if (drug.nursingConsiderations.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.MedicalServices,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier
                                                .size(20.dp)
                                                .padding(start = 6.dp)
                                        )
                                        Text(
                                            text = "ملاحظات بالینی و مراقبت‌های پرستاری",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = drug.nursingConsiderations,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        lineHeight = 20.sp
                                    )
                                }
                            }
                        }

                        // Clinical Information Cards
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f))
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                if (drug.tradeNames.isNotBlank()) {
                                    DrugDetailRow("نام‌های تجاری معروف", drug.tradeNames)
                                }
                                if (drug.pharmClass.isNotBlank() || drug.therapeuticClass.isNotBlank()) {
                                    val classText = buildString {
                                        if (drug.pharmClass.isNotBlank()) append("رده فارماکولوژیک: ${drug.pharmClass}")
                                        if (drug.pharmClass.isNotBlank() && drug.therapeuticClass.isNotBlank()) append(" | ")
                                        if (drug.therapeuticClass.isNotBlank()) append("رده درمانی: ${drug.therapeuticClass}")
                                    }
                                    DrugDetailRow("دسته‌بندی دارویی", classText)
                                }
                                if (drug.availableForms.isNotBlank()) {
                                    DrugDetailRow("اشکال دارویی موجود", drug.availableForms)
                                }
                                if (drug.pregnancyCategory.isNotBlank()) {
                                    DrugDetailRow("رده مصرف در بارداری (FDA)", "رده ${drug.pregnancyCategory}")
                                }

                                DrugDetailRow("اندیکاسیون‌ها و موارد مصرف", drug.indications)
                                DrugDetailRow("عوارض جانبی شایع و مهم", drug.sideEffects)
                                DrugDetailRow("تداخلات دارویی", drug.drugInteractions)
                                DrugDetailRow("موارد منع مصرف", drug.contraindications)

                                if (drug.precautions.isNotBlank()) {
                                    DrugDetailRow("موارد احتیاط و هشدارها", drug.precautions)
                                }

                                if (drug.antidote.isNotBlank()) {
                                    DrugDetailRow("پادزهر / آنتی‌دوت", drug.antidote)
                                }

                                if (drug.source.isNotBlank()) {
                                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                                    DrugDetailRow("منبع مرجع اطلاعات", drug.source)
                                }
                                if (drug.verifiedBy.isNotBlank()) {
                                    DrugDetailRow("تأیید‌کننده بالینی", drug.verifiedBy)
                                }
                                if (drug.fileLastUpdated.isNotBlank()) {
                                    DrugDetailRow("آخرین به‌روزرسانی رفرنس", drug.fileLastUpdated)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = onDismiss,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("بستن", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun DrugDetailRow(label: String, value: String) {
    if (value.isNotBlank()) {
        Column(modifier = Modifier.padding(vertical = 5.dp)) {
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 19.sp
            )
        }
    }
}
