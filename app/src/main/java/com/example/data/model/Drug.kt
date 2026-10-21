package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class CalculationMethod(val value: String, val label: String, val unitLabel: String) {
    FIXED("fixed", "Fixed Dose", "mg"),
    WEIGHT_MG_KG("weight_mg_kg", "Weight-based (mg/kg)", "mg/kg"),
    INFUSION_MCG_KG_MIN("infusion_mcg_kg_min", "Infusion (mcg/kg/min)", "mcg/kg/min"),
    BSA_MG_M2("bsa_mg_m2", "BSA-based (mg/m²)", "mg/m²"),
    UNITS("units", "Units", "Units"),
    MEQ("mEq", "mEq", "mEq"),
    DRIP_RATE("drip_rate", "Drip Rate (gtt/min)", "gtt/mL");

    companion object {
        fun fromString(method: String): CalculationMethod {
            val normalized = method.trim().lowercase()
            return entries.firstOrNull { 
                it.value.lowercase() == normalized || it.name.lowercase() == normalized 
            } ?: FIXED
        }
    }
}

data class RenalAdjustmentTier(
    val crclMin: Double,
    val crclMax: Double,
    val dosePercentage: Double,
    val note: String? = null
)

@Entity(tableName = "drugs")
data class Drug(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val drugName: String,
    val calculationMethod: String, // "fixed", "weight_mg_kg", "infusion_mcg_kg_min", "bsa_mg_m2", "units", "mEq", "drip_rate"
    val doseValue: Double,
    val concentrationMgMl: Double? = null,
    val maxSafeDose: Double? = null,
    val adultDoseDisplay: String = "",
    val indications: String = "",
    val contraindications: String = "",
    val antidote: String = "",
    val drugInteractions: String = "",
    val verifiedBy: String = "",
    val approvalDate: String = "",
    val fileLastUpdated: String = "",
    val drugClass: String? = null, // e.g. "opioid"
    val mmeFactor: Double? = null, // Morphine Milligram Equivalent conversion factor
    val isHighRisk: Boolean = false, // High-alert medication requiring double-check
    val renalAdjustmentsJson: String? = null, // JSON string of List<RenalAdjustmentTier>
    val genericNameEn: String = "",
    val tradeNames: String = "",
    val pharmClass: String = "",
    val therapeuticClass: String = "",
    val pregnancyCategory: String = "",
    val availableForms: String = "",
    val precautions: String = "",
    val sideEffects: String = "",
    val nursingConsiderations: String = "",
    val source: String = "",
    val needsHumanReview: Boolean = false
) {
    fun getMethodEnum(): CalculationMethod = CalculationMethod.fromString(calculationMethod)

    fun getRenalAdjustments(): List<RenalAdjustmentTier> {
        if (renalAdjustmentsJson.isNullOrBlank()) return emptyList()
        return try {
            val array = org.json.JSONArray(renalAdjustmentsJson)
            val list = mutableListOf<RenalAdjustmentTier>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                list.add(
                    RenalAdjustmentTier(
                        crclMin = obj.optDouble("crcl_min", 0.0),
                        crclMax = obj.optDouble("crcl_max", 999.0),
                        dosePercentage = obj.optDouble("dose_percentage", 100.0),
                        note = if (obj.has("note") && !obj.isNull("note")) obj.optString("note") else null
                    )
                )
            }
            list
        } catch (e: Exception) {
            emptyList()
        }
    }
}
