package com.example

import com.example.data.model.Drug
import com.example.domain.DoseCalculator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DoseCalculatorTest {

    @Test
    fun testFixedDose() {
        val drug = Drug(
            drugName = "Paracetamol",
            calculationMethod = "fixed",
            doseValue = 1000.0,
            maxSafeDose = 4000.0
        )
        val result = DoseCalculator.calculate(drug)
        assertEquals("1000.0 mg", result.calculatedDoseText)
        assertEquals(1000.0, result.primaryValue!!, 0.01)
        assertFalse(result.isExceedingMax)
    }

    @Test
    fun testWeightBasedDose() {
        val drug = Drug(
            drugName = "Ceftriaxone",
            calculationMethod = "weight_mg_kg",
            doseValue = 50.0,
            maxSafeDose = 2000.0
        )
        val result = DoseCalculator.calculate(drug, patientWeightKg = 30.0) // 50 * 30 = 1500 mg
        assertEquals("1500.00 mg", result.calculatedDoseText)
        assertEquals(1500.0, result.primaryValue!!, 0.01)
        assertFalse(result.isExceedingMax)

        // Test safety max breach
        val resultExceed = DoseCalculator.calculate(drug, patientWeightKg = 50.0) // 50 * 50 = 2500 mg > 2000 mg
        assertTrue(resultExceed.isExceedingMax)
    }

    @Test
    fun testInfusionRateDose() {
        val drug = Drug(
            drugName = "Dopamine",
            calculationMethod = "infusion_mcg_kg_min",
            doseValue = 5.0,
            concentrationMgMl = 1.6,
            maxSafeDose = 1000.0
        )
        // mcg/min = 5 * 70 = 350 mcg/min
        // mL/hr = (350 * 60) / (1.6 * 1000) = 21000 / 1600 = 13.125 mL/hr
        val result = DoseCalculator.calculate(drug, patientWeightKg = 70.0)
        assertEquals("350.00 mcg/min", result.calculatedDoseText)
        assertEquals(13.125, result.secondaryValue!!, 0.01)
        assertFalse(result.isExceedingMax)
    }

    @Test
    fun testBsaBasedDose() {
        val drug = Drug(
            drugName = "Cisplatin",
            calculationMethod = "bsa_mg_m2",
            doseValue = 50.0,
            maxSafeDose = 100.0
        )
        // H = 160 cm, W = 60 kg -> BSA = sqrt(160 * 60 / 3600) = sqrt(2.666) = 1.633 m2
        // Dose = 50 * 1.633 = 81.65 mg
        val result = DoseCalculator.calculate(drug, patientWeightKg = 60.0, patientHeightCm = 160.0)
        assertEquals(1.633, result.bsaValue!!, 0.01)
        assertEquals(81.65, result.primaryValue!!, 0.1)
        assertFalse(result.isExceedingMax)
    }

    @Test
    fun testDripRateDose() {
        val drug = Drug(
            drugName = "Normal Saline",
            calculationMethod = "drip_rate",
            doseValue = 1000.0,
            maxSafeDose = 3000.0
        )
        // (1000 mL * 20 gtt/mL) / 480 min (8 hours) = 41.67 gtt/min
        val result20 = DoseCalculator.calculate(
            drug = drug,
            infusionVolumeMl = 1000.0,
            infusionTimeMinutes = 480.0,
            dropFactorGttMl = 20
        )
        assertEquals("41.7 gtt/min", result20.calculatedDoseText)
        assertEquals(41.67, result20.primaryValue!!, 0.1)
        assertFalse(result20.isExceedingMax)

        // Microdrip (60 gtt/mL): (500 mL * 60 gtt/mL) / 120 min = 250.0 gtt/min
        val result60 = DoseCalculator.calculate(
            drug = drug,
            infusionVolumeMl = 500.0,
            infusionTimeMinutes = 120.0,
            dropFactorGttMl = 60
        )
        assertEquals("250.0 gtt/min", result60.calculatedDoseText)
        assertEquals(250.0, result60.primaryValue!!, 0.01)

        // Blood set (10 gtt/mL): (300 mL * 10 gtt/mL) / 180 min = 16.67 gtt/min
        val result10 = DoseCalculator.calculate(
            drug = drug,
            infusionVolumeMl = 300.0,
            infusionTimeMinutes = 180.0,
            dropFactorGttMl = 10
        )
        assertEquals("16.7 gtt/min", result10.calculatedDoseText)
        assertEquals(16.67, result10.primaryValue!!, 0.1)

        // Standard 15 gtt/mL: (1000 mL * 15 gtt/mL) / 60 min = 250.0 gtt/min
        val result15 = DoseCalculator.calculate(
            drug = drug,
            infusionVolumeMl = 1000.0,
            infusionTimeMinutes = 60.0,
            dropFactorGttMl = 15
        )
        assertEquals("250.0 gtt/min", result15.calculatedDoseText)
        assertEquals(250.0, result15.primaryValue!!, 0.01)
    }
}
