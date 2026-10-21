package com.example.ui.medications.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

data class UnitConversionItem(
    val fromUnit: String,
    val toUnit: String,
    val factorText: String,
    val description: String,
    val category: String
)

data class ElectrolyteValenceItem(
    val nameFa: String,
    val nameEn: String,
    val symbol: String,
    val valence: Int,
    val atomicWeight: Double,
    val oneMeqInMg: String,
    val clinicalRole: String
)

val STATIC_UNIT_CONVERSIONS = listOf(
    UnitConversionItem(
        fromUnit = "1 kg (کیلوگرم)",
        toUnit = "1000 g (گرم)",
        factorText = "1 kg = 1000 g",
        description = "تبدیل جرم اصلی برای وزن بیمار و مقادیر دارویی بزرگ",
        category = "جرم و وزن"
    ),
    UnitConversionItem(
        fromUnit = "1 g (گرم)",
        toUnit = "1000 mg (میلی‌گرم)",
        factorText = "1 g = 1000 mg",
        description = "تبدیل رایج برای ویال‌ها و پودرهای تزریقی (مانند ونکومایسین، سفازولین)",
        category = "جرم و وزن"
    ),
    UnitConversionItem(
        fromUnit = "1 mg (میلی‌گرم)",
        toUnit = "1000 mcg (میکروگرم)",
        factorText = "1 mg = 1000 mcg (μg)",
        description = "تبدیل دقیق برای داروهای اینوتروپ و وازوپرسور (دوپامین، نوراپینفرین، فنتانیل)",
        category = "جرم و وزن"
    ),
    UnitConversionItem(
        fromUnit = "1 L (لیتر)",
        toUnit = "1000 mL (میلی‌لیتر)",
        factorText = "1 L = 1000 mL",
        description = "حجم سرم‌ها و انفوزیون مایعات وریدی",
        category = "حجم مایعات"
    ),
    UnitConversionItem(
        fromUnit = "1 mL (میلی‌لیتر)",
        toUnit = "1 cc (سانتی‌متر مکعب)",
        factorText = "1 mL = 1 cc",
        description = "برابری کامل و یک‌به‌یک حجم سرنگ‌ها و مایعات دارویی",
        category = "حجم مایعات"
    ),
    UnitConversionItem(
        fromUnit = "1 m (متر)",
        toUnit = "100 cm = 1000 mm",
        factorText = "1 m = 100 cm = 1000 mm",
        description = "اندازه‌گیری قد بیمار جهت محاسبه مساحت سطح بدن (BSA) و BMI",
        category = "طول و ابعاد"
    )
)

val STATIC_ELECTROLYTE_VALENCES = listOf(
    ElectrolyteValenceItem(
        nameFa = "پتاسیم",
        nameEn = "Potassium",
        symbol = "K⁺",
        valence = 1,
        atomicWeight = 39.1,
        oneMeqInMg = "39.1 mg",
        clinicalRole = "کاتیون اصلی درون‌سلولی؛ تنظیم پتانسیل غشای سلولی و ریتم قلب"
    ),
    ElectrolyteValenceItem(
        nameFa = "سدیم",
        nameEn = "Sodium",
        symbol = "Na⁺",
        valence = 1,
        atomicWeight = 23.0,
        oneMeqInMg = "23.0 mg",
        clinicalRole = "کاتیون اصلی خارج‌سلولی؛ تنظیم حجم مایعات بدن و اسمولالیته"
    ),
    ElectrolyteValenceItem(
        nameFa = "منیزیم",
        nameEn = "Magnesium",
        symbol = "Mg²⁺",
        valence = 2,
        atomicWeight = 24.3,
        oneMeqInMg = "12.15 mg",
        clinicalRole = "کوآنزیم حیاتی فعالیت‌های عصبی-عضلانی و آنزیمی"
    ),
    ElectrolyteValenceItem(
        nameFa = "کلسیم",
        nameEn = "Calcium",
        symbol = "Ca²⁺",
        valence = 2,
        atomicWeight = 40.1,
        oneMeqInMg = "20.05 mg",
        clinicalRole = "انقباض عضلات، هدایت پیام عصبی و فاکتور انعقاد خون"
    ),
    ElectrolyteValenceItem(
        nameFa = "کلراید",
        nameEn = "Chloride",
        symbol = "Cl⁻",
        valence = 1,
        atomicWeight = 35.5,
        oneMeqInMg = "35.5 mg",
        clinicalRole = "آنیون اصلی خارج‌سلولی؛ حفظ تعادل اسید-باز و خنثایی الکتریکی"
    )
)

@Composable
fun ClinicalReferenceTablesDialog(
    onDismiss: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Dialog(
            onDismissRequest = onDismiss,
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .fillMaxHeight(0.90f),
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
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.TableChart,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "جدول مرجع بالینی",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "تبدیل واحدهای پرکاربرد و ظرفیت الکترولیت‌ها (mEq)",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        IconButton(onClick = onDismiss) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "بستن",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Navigation Tab Row
                    Surface(
                        shape = RoundedCornerShape(12.dp),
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
                                            imageVector = Icons.Default.Calculate,
                                            contentDescription = null,
                                            modifier = Modifier.padding(start = 4.dp)
                                        )
                                        Text("تبدیل واحدها", fontWeight = FontWeight.Bold)
                                    }
                                }
                            )
                            Tab(
                                selected = selectedTab == 1,
                                onClick = { selectedTab = 1 },
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Science,
                                            contentDescription = null,
                                            modifier = Modifier.padding(start = 4.dp)
                                        )
                                        Text("ظرفیت الکترولیت‌ها (mEq)", fontWeight = FontWeight.Bold)
                                    }
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState())
                    ) {
                        if (selectedTab == 0) {
                            UnitConversionsSection()
                        } else {
                            ElectrolyteValencesSection()
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = onDismiss,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("بستن جدول مرجع", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun UnitConversionsSection() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(start = 8.dp)
                )
                Text(
                    text = "جدول ثابت ضرایب تبدیل واحدهای استاندارد دارویی و بالینی در بخش‌های مراقبت ویژه و بستری.",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    lineHeight = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        STATIC_UNIT_CONVERSIONS.forEach { item ->
            UnitConversionRowCard(item = item)
            Spacer(modifier = Modifier.height(8.dp))
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Quick Rule of Thumb Box
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
            )
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "💡 قانون سرانگشتی تبدیل درصد به غلظت داروها:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "• هر ۱٪ درصد وزنی-حجمی (w/v) برابر با ۱۰ میلی‌گرم بر میلی‌لیتر (mg/mL) است.\n• فرمول: mg/mL = درصد × ۱۰ (مثال: ۱۰٪ = ۱۰۰ mg/mL | ۵٪ = ۵۰ mg/mL | ۰.۹٪ = ۹ mg/mL)",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
fun UnitConversionRowCard(item: UnitConversionItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier.padding(start = 6.dp)
                    ) {
                        Text(
                            text = item.category,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.description,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.outline,
                    lineHeight = 16.sp
                )
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(
                    text = item.factorText,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
fun ElectrolyteValencesSection() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.35f)
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Science,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.padding(start = 6.dp)
                    )
                    Text(
                        text = "فرمول تبدیل میلی‌اکی‌والان (mEq) و میلی‌گرم (mg):",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "• mEq = (mg × Valence) ÷ جرم مولی (MW)\n• mg = (mEq × MW) ÷ Valence (ظرفیت یون)",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    lineHeight = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        STATIC_ELECTROLYTE_VALENCES.forEach { item ->
            ElectrolyteValenceRowCard(item = item)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun ElectrolyteValenceRowCard(item: ElectrolyteValenceItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = item.symbol,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "${item.nameFa} (${item.nameEn})",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "جرم مولی (MW): ${item.atomicWeight} g/mol",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "ظرفیت (Valence): ",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "${item.valence}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.clinicalRole,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                    lineHeight = 16.sp
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.padding(start = 6.dp)
                ) {
                    Text(
                        text = "1 mEq = ${item.oneMeqInMg}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}
