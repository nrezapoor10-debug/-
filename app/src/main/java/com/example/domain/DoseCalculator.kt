package com.example.domain

import com.example.data.model.CalculationMethod
import com.example.data.model.Drug
import kotlin.math.sqrt

data class CalculationResult(
    val calculatedDoseText: String,
    val primaryValue: Double?,
    val secondaryValue: Double? = null,
    val secondaryValueText: String? = null,
    val bsaValue: Double? = null,
    val formulaExplanation: String,
    val isExceedingMax: Boolean = false,
    val maxSafeDose: Double? = null,
    val isHighDripRate: Boolean = false,
    val highDripAdvisory: String? = null
)

object DoseCalculator {

    const val PERSIAN_SAFETY_WARNING = "هشدار: دوز محاسبه‌شده بیشتر از سقف ایمن ثبت‌شده در فایل است — قبل از تجویز بررسی شود."
    const val FAST_DRIP_RATE_ADVISORY = "این سرعت برای شمارش دستی خیلی سریع است — افزایش غلظت دارو یا استفاده از ست میکرو (۶۰ قطره/میلی‌لیتر) را در نظر بگیرید."

    /**
     * Converts optional percentage concentration (e.g., "10%", "0.9%", "5%") to mg/mL
     * Formula: mg/mL = percentage * 10 (e.g. 10% -> 100 mg/mL)
     * Returns Pair(percentage, convertedMgMl) if input is percentage format, null otherwise.
     */
    fun parsePercentageToMgMl(input: String): Pair<Double, Double>? {
        val trimmed = input.trim()
        if (!trimmed.contains("%")) return null
        val numericPart = trimmed.replace("%", "").trim()
        val percent = numericPart.toDoubleOrNull() ?: return null
        if (percent < 0) return null
        val mgMl = percent * 10.0
        return Pair(percent, mgMl)
    }

    fun calculate(
        drug: Drug,
        patientWeightKg: Double? = null,
        patientHeightCm: Double? = null,
        infusionVolumeMl: Double? = null,
        infusionTimeMinutes: Double? = null,
        dropFactorGttMl: Int = 20
    ): CalculationResult {
        val method = drug.getMethodEnum()
        val doseVal = drug.doseValue
        val maxSafe = drug.maxSafeDose

        return when (method) {
            CalculationMethod.FIXED -> {
                val isExceeding = maxSafe != null && doseVal > maxSafe
                CalculationResult(
                    calculatedDoseText = "$doseVal mg",
                    primaryValue = doseVal,
                    formulaExplanation = "Fixed standard dose = $doseVal mg",
                    isExceedingMax = isExceeding,
                    maxSafeDose = maxSafe
                )
            }

            CalculationMethod.WEIGHT_MG_KG -> {
                val weight = patientWeightKg ?: 0.0
                val finalDose = doseVal * weight
                val isExceeding = maxSafe != null && finalDose > maxSafe
                CalculationResult(
                    calculatedDoseText = if (weight > 0) String.format("%.2f mg", finalDose) else "Enter weight",
                    primaryValue = finalDose,
                    formulaExplanation = "Dose = $doseVal mg/kg × ${if (weight > 0) "$weight kg" else "[Weight]"}",
                    isExceedingMax = isExceeding && weight > 0,
                    maxSafeDose = maxSafe
                )
            }

            CalculationMethod.INFUSION_MCG_KG_MIN -> {
                val weight = patientWeightKg ?: 0.0
                val mcgPerMin = doseVal * weight

                val conc = drug.concentrationMgMl
                var mlPerHour: Double? = null
                var mlPerHourText: String? = null

                if (conc != null && conc > 0 && weight > 0) {
                    // Formula: (mcg/min × 60) ÷ (concentration_mg_ml × 1000)
                    mlPerHour = (mcgPerMin * 60.0) / (conc * 1000.0)
                    mlPerHourText = String.format("%.2f mL/hr", mlPerHour)
                }

                val isExceeding = maxSafe != null && mcgPerMin > maxSafe

                CalculationResult(
                    calculatedDoseText = if (weight > 0) String.format("%.2f mcg/min", mcgPerMin) else "Enter weight",
                    primaryValue = mcgPerMin,
                    secondaryValue = mlPerHour,
                    secondaryValueText = mlPerHourText,
                    formulaExplanation = buildString {
                        append("mcg/min = $doseVal mcg/kg/min × ${if (weight > 0) "$weight kg" else "[Weight]"}")
                        if (conc != null && conc > 0) {
                            append("\nInfusion Rate = (mcg/min × 60) ÷ (${conc} mg/mL × 1000)")
                        }
                    },
                    isExceedingMax = isExceeding && weight > 0,
                    maxSafeDose = maxSafe
                )
            }

            CalculationMethod.BSA_MG_M2 -> {
                val h = patientHeightCm ?: 0.0
                val w = patientWeightKg ?: 0.0
                val bsa = if (h > 0 && w > 0) sqrt((h * w) / 3600.0) else 0.0
                val finalDose = doseVal * bsa
                val isExceeding = maxSafe != null && finalDose > maxSafe

                CalculationResult(
                    calculatedDoseText = if (bsa > 0) String.format("%.2f mg", finalDose) else "Enter height & weight",
                    primaryValue = finalDose,
                    bsaValue = if (bsa > 0) bsa else null,
                    formulaExplanation = buildString {
                        append("Mosteller BSA = √(($h cm × $w kg) / 3600) = ${if (bsa > 0) String.format("%.2f m²", bsa) else "[BSA]"}\n")
                        append("Dose = $doseVal mg/m² × ${if (bsa > 0) String.format("%.2f m²", bsa) else "[BSA]"}")
                    },
                    isExceedingMax = isExceeding && bsa > 0,
                    maxSafeDose = maxSafe
                )
            }

            CalculationMethod.UNITS -> {
                val isExceeding = maxSafe != null && doseVal > maxSafe
                CalculationResult(
                    calculatedDoseText = "$doseVal Units",
                    primaryValue = doseVal,
                    formulaExplanation = "Fixed standard units = $doseVal Units",
                    isExceedingMax = isExceeding,
                    maxSafeDose = maxSafe
                )
            }

            CalculationMethod.MEQ -> {
                val isExceeding = maxSafe != null && doseVal > maxSafe
                CalculationResult(
                    calculatedDoseText = "$doseVal mEq",
                    primaryValue = doseVal,
                    formulaExplanation = "Fixed electrolyte dose = $doseVal mEq",
                    isExceedingMax = isExceeding,
                    maxSafeDose = maxSafe
                )
            }

            CalculationMethod.DRIP_RATE -> {
                val volume = infusionVolumeMl ?: doseVal
                val timeMin = infusionTimeMinutes ?: 60.0
                val gttPerMin = if (timeMin > 0) (volume * dropFactorGttMl) / timeMin else 0.0
                val isExceeding = maxSafe != null && (volume > maxSafe || gttPerMin > maxSafe)
                val isHighDrip = gttPerMin > 100.0 && timeMin > 0

                CalculationResult(
                    calculatedDoseText = if (timeMin > 0) String.format("%.1f gtt/min", gttPerMin) else "Enter time",
                    primaryValue = gttPerMin,
                    secondaryValue = volume,
                    secondaryValueText = "$volume mL over $timeMin min",
                    formulaExplanation = "Drip Rate (gtt/min) = ($volume mL × $dropFactorGttMl gtt/mL) ÷ $timeMin min",
                    isExceedingMax = isExceeding && timeMin > 0,
                    maxSafeDose = maxSafe,
                    isHighDripRate = isHighDrip,
                    highDripAdvisory = if (isHighDrip) FAST_DRIP_RATE_ADVISORY else null
                )
            }
        }
    }
}
