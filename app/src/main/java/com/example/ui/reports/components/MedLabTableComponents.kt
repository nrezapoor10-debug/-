package com.example.ui.reports.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Drug
import com.example.ui.medications.MedicationsViewModel
import com.example.ui.reports.MedLabRow

val STANDARD_ROUTES = listOf(
    "خوراکی",
    "وریدی",
    "عضلانی",
    "زیرجلدی",
    "زیرزبانی",
    "استنشاقی",
    "رکتال",
    "موضعی",
    "چشمی",
    "سایر"
)

data class MaxSafeDoseWarning(
    val enteredValue: Double,
    val maxSafeValue: Double,
    val unit: String
)

/**
 * Normalizes text for search and spelling tolerance
 */
fun normalizeText(text: String): String {
    return MedicationsViewModel.normalizeForSearch(text)
}

/**
 * Calculates Levenshtein distance for spelling tolerance
 */
fun calculateLevenshtein(s1: String, s2: String): Int {
    val m = s1.length
    val n = s2.length
    val dp = Array(m + 1) { IntArray(n + 1) }
    for (i in 0..m) dp[i][0] = i
    for (j in 0..n) dp[0][j] = j
    for (i in 1..m) {
        for (j in 1..n) {
            val cost = if (s1[i - 1] == s2[j - 1]) 0 else 1
            dp[i][j] = minOf(
                dp[i - 1][j] + 1,
                dp[i][j - 1] + 1,
                dp[i - 1][j - 1] + cost
            )
        }
    }
    return dp[m][n]
}

/**
 * Finds up to [limit] matching drugs with spelling tolerance
 */
fun findMatchingDrugs(query: String, allDrugs: List<Drug>, limit: Int = 3): List<Drug> {
    val trimmed = query.trim()
    if (trimmed.length < 2) return emptyList()
    val normQuery = normalizeText(trimmed)
    val compactQuery = normQuery.replace(" ", "")

    data class ScoredDrug(val drug: Drug, val score: Int)

    val scored = mutableListOf<ScoredDrug>()

    for (drug in allDrugs) {
        val pName = normalizeText(drug.drugName)
        val gName = normalizeText(drug.genericNameEn)
        val tName = normalizeText(drug.tradeNames)

        val pCompact = pName.replace(" ", "")
        val gCompact = gName.replace(" ", "")

        val score: Int? = when {
            pCompact == compactQuery || gCompact == compactQuery -> 100
            pCompact.startsWith(compactQuery) || gCompact.startsWith(compactQuery) -> 85
            pCompact.contains(compactQuery) || gCompact.contains(compactQuery) -> 70
            tName.contains(compactQuery) -> 60
            else -> {
                // Spelling tolerance: check Levenshtein distance on words
                val pWords = pName.split(" ").filter { it.length >= 2 }
                val gWords = gName.split(" ").filter { it.length >= 2 }
                val allWords = pWords + gWords

                val minDistance = allWords.minOfOrNull { word ->
                    calculateLevenshtein(word, normQuery)
                } ?: 99

                val allowedDistance = if (normQuery.length <= 4) 1 else 2
                if (minDistance <= allowedDistance) {
                    40 - minDistance
                } else null
            }
        }

        if (score != null && score > 0) {
            scored.add(ScoredDrug(drug, score))
        }
    }

    return scored.sortedByDescending { it.score }
        .map { it.drug }
        .distinctBy { it.drugName }
        .take(limit)
}

/**
 * Finds best matched drug reference for a given row name
 */
fun findBestMatchedDrug(query: String, allDrugs: List<Drug>): Drug? {
    val trimmed = query.trim()
    if (trimmed.length < 2) return null
    val normQuery = normalizeText(trimmed)
    val compactQuery = normQuery.replace(" ", "")

    // 1. Exact match on drugName or genericNameEn
    allDrugs.firstOrNull {
        normalizeText(it.drugName).replace(" ", "") == compactQuery ||
        normalizeText(it.genericNameEn).replace(" ", "") == compactQuery
    }?.let { return it }

    // 2. High confidence match
    val topMatches = findMatchingDrugs(query, allDrugs, limit = 1)
    return topMatches.firstOrNull()
}

/**
 * Checks if the chosen route is mentioned in drug's available forms or dose text
 */
fun isRouteMentionedInDrug(route: String, drug: Drug): Boolean {
    if (route.isBlank()) return true // Route is optional (e.g. for labs)
    val combinedText = normalizeText("${drug.availableForms} ${drug.adultDoseDisplay}")

    val keywords: List<String> = when (route) {
        "خوراکی" -> listOf("خوراکی", "oral", "po", "قرص", "کپسول", "شربت", "tablet", "tab", "cap", "capsule", "syrup", "suspension", "قطره خوراکی", "دهانی")
        "وریدی" -> listOf("وریدی", "iv", "intravenous", "انفیوژن", "ویال", "تزریق", "infusion", "vial", "آمپول", "تزریقی")
        "عضلانی" -> listOf("عضلانی", "im", "intramuscular", "تزریق", "آمپول", "تزریقی", "amp")
        "زیرجلدی" -> listOf("زیرجلدی", "sc", "sq", "subcutaneous", "قلم", "تزریق", "pen")
        "زیرزبانی" -> listOf("زیرزبانی", "sublingual", "sl")
        "استنشاقی" -> listOf("استنشاقی", "inh", "inhalation", "inhaler", "اسپری", "نبولایزر", "nebulizer")
        "رکتال" -> listOf("رکتال", "rectal", "شیاف", "suppository", "انما", "enema", "مقعدی")
        "موضعی" -> listOf("موضعی", "topical", "پماد", "کرم", "ژل", "ointment", "cream", "gel", "محلول موضعی")
        "چشمی" -> listOf("چشمی", "ophthalmic", "eye", "قطره چشمی", "پماد چشمی")
        "سایر" -> emptyList()
        else -> {
            val normCustom = normalizeText(route)
            if (normCustom.isNotBlank()) listOf(normCustom) else emptyList()
        }
    }

    if (keywords.isEmpty()) return true
    return keywords.any { kw ->
        val normKw = normalizeText(kw)
        normKw.isNotBlank() && combinedText.contains(normKw)
    }
}

/**
 * Checks if entered dose exceeds max safe dose when units match
 */
fun checkMaxSafeDoseExceeded(enteredDose: String, drug: Drug): MaxSafeDoseWarning? {
    val maxSafe = drug.maxSafeDose ?: return null
    if (maxSafe <= 0.0) return null

    val drugUnit = drug.getMethodEnum().unitLabel.trim().lowercase()
    if (enteredDose.isBlank()) return null

    val normalizedDose = normalizeText(enteredDose)

    // Regex to match a number and following unit (e.g. 100 mg, 80 میلی گرم)
    val regex = Regex("""([0-9]+(?:\.[0-9]+)?)\s*([a-zA-Z\u0600-\u06FF/]*)""")
    val match = regex.find(normalizedDose) ?: return null

    val numberStr = match.groupValues[1]
    val unitStr = match.groupValues[2].trim().lowercase()
    val enteredNumber = numberStr.toDoubleOrNull() ?: return null

    val unitsMatch = when {
        unitStr.isEmpty() -> false
        drugUnit == "mg" && (unitStr == "mg" || (unitStr.contains("میلی") && unitStr.contains("گرم")) || unitStr == "میلیگرم") -> true
        drugUnit == "mcg" && (unitStr == "mcg" || unitStr == "ug" || (unitStr.contains("میکرو") && unitStr.contains("گرم"))) -> true
        drugUnit == "g" && (unitStr == "g" || unitStr == "گرم" || unitStr == "gram") -> true
        drugUnit == "units" && (unitStr == "units" || unitStr == "unit" || unitStr == "u" || unitStr == "واحد") -> true
        drugUnit == "meq" && (unitStr == "meq" || unitStr.contains("اکی")) -> true
        drugUnit == "mg/kg" && (unitStr == "mg/kg" || (unitStr.contains("میلی") && unitStr.contains("کیلو"))) -> true
        unitStr.equals(drugUnit, ignoreCase = true) -> true
        else -> false
    }

    if (unitsMatch && enteredNumber > maxSafe) {
        return MaxSafeDoseWarning(
            enteredValue = enteredNumber,
            maxSafeValue = maxSafe,
            unit = drug.getMethodEnum().unitLabel
        )
    }
    return null
}

@Composable
fun MedLabTableView(
    rows: List<MedLabRow>,
    allDrugs: List<Drug>,
    onAddRow: () -> Unit,
    onRemoveRow: (String) -> Unit,
    onUpdateRowName: (String, String) -> Unit,
    onUpdateRowDoseAmount: (String, String) -> Unit,
    onUpdateRowRoute: (String, String) -> Unit,
    onUpdateRowCustomRoute: (String, String) -> Unit,
    onUpdateRowTime: (String, String) -> Unit,
    onToggleExpandReference: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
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
            Text(
                text = "جدول داروها و آزمایشات (اختیاری):",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Rows as small cards
            rows.forEach { row ->
                val matchingSuggestions = remember(row.name, allDrugs) {
                    findMatchingDrugs(row.name, allDrugs, limit = 3)
                }

                val matchedDrug = remember(row.name, allDrugs) {
                    findBestMatchedDrug(row.name, allDrugs)
                }

                MedLabRowCard(
                    row = row,
                    matchingSuggestions = matchingSuggestions,
                    matchedDrug = matchedDrug,
                    onUpdateName = { onUpdateRowName(row.id, it) },
                    onUpdateDoseAmount = { onUpdateRowDoseAmount(row.id, it) },
                    onUpdateRoute = { onUpdateRowRoute(row.id, it) },
                    onUpdateCustomRoute = { onUpdateRowCustomRoute(row.id, it) },
                    onUpdateTime = { onUpdateRowTime(row.id, it) },
                    onRemove = { onRemoveRow(row.id) },
                    onToggleExpand = { onToggleExpandReference(row.id) }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            // "+ افزودن ردیف" Button
            OutlinedButton(
                onClick = onAddRow,
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                modifier = Modifier.align(Alignment.Start)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "افزودن ردیف", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun MedLabRowCard(
    row: MedLabRow,
    matchingSuggestions: List<Drug>,
    matchedDrug: Drug?,
    onUpdateName: (String) -> Unit,
    onUpdateDoseAmount: (String) -> Unit,
    onUpdateRoute: (String) -> Unit,
    onUpdateCustomRoute: (String) -> Unit,
    onUpdateTime: (String) -> Unit,
    onRemove: () -> Unit,
    onToggleExpand: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            // Line 1: نام دارو / آزمایش (on its own full-width line)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = row.name,
                    onValueChange = onUpdateName,
                    placeholder = {
                        Text(
                            text = "نام دارو / آزمایش (مثال: لازیکس / FBS)",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f)
                        )
                    },
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier.weight(1f)
                )

                IconButton(
                    onClick = onRemove,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "حذف ردیف",
                        tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Up to 3 matching drugs from local database while typing (tapping only fixes spelling)
            if (matchingSuggestions.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "پیشنهاد نام:",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    matchingSuggestions.forEach { drug ->
                        SuggestionChip(
                            onClick = { onUpdateName(drug.drugName) },
                            label = {
                                Text(
                                    text = drug.drugName,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            },
                            colors = SuggestionChipDefaults.suggestionChipColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                            ),
                            border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                            modifier = Modifier.height(28.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Line 2: مقدار, نحوه تجویز and ساعت side by side
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // مقدار (renamed from مقدار/نتیجه to مقدار)
                OutlinedTextField(
                    value = row.doseAmount,
                    onValueChange = onUpdateDoseAmount,
                    label = { Text("مقدار", fontSize = 10.sp) },
                    placeholder = { Text("۲۰mg / ۹۵", fontSize = 11.sp) },
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier.weight(1.05f)
                )

                // نحوه تجویز (dropdown)
                RouteDropdownSelector(
                    selectedRoute = row.route,
                    onRouteSelected = onUpdateRoute,
                    modifier = Modifier.weight(1.25f)
                )

                // ساعت
                OutlinedTextField(
                    value = row.time,
                    onValueChange = onUpdateTime,
                    label = { Text("ساعت", fontSize = 10.sp) },
                    placeholder = { Text("۰۸:۰۰", fontSize = 11.sp) },
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier.weight(0.9f)
                )
            }

            // If route == "سایر", open a short text field for custom route
            if (row.route == "سایر") {
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = row.customRoute,
                    onValueChange = onUpdateCustomRoute,
                    label = { Text("نحوه تجویز سفارشی", fontSize = 10.sp) },
                    placeholder = { Text("مثال: پچ پوستی، انفوزیون اپیدورال...", fontSize = 11.sp) },
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Advisory Drug Reference Section
            if (matchedDrug != null) {
                Spacer(modifier = Modifier.height(8.dp))
                DrugReferenceBar(
                    drug = matchedDrug,
                    row = row,
                    isExpanded = row.isReferenceExpanded,
                    onToggleExpand = onToggleExpand
                )
            }
        }
    }
}

@Composable
fun RouteDropdownSelector(
    selectedRoute: String,
    onRouteSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        OutlinedTextField(
            value = selectedRoute.ifBlank { "نحوه تجویز" },
            onValueChange = {},
            readOnly = true,
            label = { Text("نحوه تجویز", fontSize = 10.sp) },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "انتخاب نحوه تجویز",
                    modifier = Modifier.clickable { expanded = true }
                )
            },
            singleLine = true,
            textStyle = MaterialTheme.typography.bodySmall.copy(
                fontSize = 11.sp,
                color = if (selectedRoute.isBlank()) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f) else MaterialTheme.colorScheme.onSurface
            ),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface
            ),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
        ) {
            DropdownMenuItem(
                text = { Text("(بدون نحوه تجویز — آزمایش)", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline) },
                onClick = {
                    onRouteSelected("")
                    expanded = false
                }
            )
            STANDARD_ROUTES.forEach { routeItem ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = routeItem,
                            fontSize = 12.sp,
                            fontWeight = if (routeItem == selectedRoute) FontWeight.Bold else FontWeight.Normal,
                            color = if (routeItem == selectedRoute) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    onClick = {
                        onRouteSelected(routeItem)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun DrugReferenceBar(
    drug: Drug,
    row: MedLabRow,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
    modifier: Modifier = Modifier
) {
    val routeMismatch = remember(row.effectiveRoute, drug) {
        row.effectiveRoute.isNotBlank() && !isRouteMentionedInDrug(row.effectiveRoute, drug)
    }

    val maxSafeWarning = remember(row.doseAmount, drug) {
        checkMaxSafeDoseExceeded(row.doseAmount, drug)
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            // Collapsed reference header line
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleExpand() },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "مرجع دارو: ${drug.drugName}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                // Badges
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (drug.isHighRisk) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "داروی پرخطر — نیاز به تأیید دو نفره",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                    }

                    if (drug.needsHumanReview) {
                        Surface(
                            color = Color(0xFFFFF3E0),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "نیاز به بررسی",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE65100),
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Icon(
                        imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = if (isExpanded) "بستن مرجع" else "مشاهده مرجع",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Expanded Reference Details
            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    if (drug.availableForms.isNotBlank()) {
                        Text(
                            text = "اشکال دارویی: ${drug.availableForms}",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 16.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                    }

                    if (drug.adultDoseDisplay.isNotBlank()) {
                        Text(
                            text = "دوز بزرگسالان در مرجع: ${drug.adultDoseDisplay}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 16.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "فقط مرجع برای مقایسه — طبق دستور پزشک ثبت کنید",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
                    )
                }
            }

            // Soft amber hint if chosen route not mentioned in available forms or dose text
            if (routeMismatch) {
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFFFF8E1),
                    border = BorderStroke(0.5.dp, Color(0xFFFFB300)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = Color(0xFFF57F17),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "این روش در مرجع این دارو دیده نشد — با دستور پزشک تطبیق دهید",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFFE65100),
                            lineHeight = 15.sp
                        )
                    }
                }
            }

            // Warning if entered value is above numeric max safe dose (same unit)
            if (maxSafeWarning != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f),
                    border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "⚠️ مقدار وارد شده (${maxSafeWarning.enteredValue}) بیشتر از حداکثر دوز مجاز در مرجع (${maxSafeWarning.maxSafeValue} ${maxSafeWarning.unit}) است.",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            lineHeight = 15.sp
                        )
                    }
                }
            }
        }
    }
}
