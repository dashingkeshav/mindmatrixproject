package com.example.reshmenammapride.domain.logic

import com.example.reshmenammapride.domain.model.InstarStage

data class AdviceResult(
    val advice: String,
    val safetyLevel: String // "Green", "Orange", "Red"
)

object SericultureLogic {

    fun determineInstarStage(daysActive: Int): InstarStage {
        return when (daysActive) {
            in 0..4 -> InstarStage.INSTAR_1
            in 5..8 -> InstarStage.INSTAR_2
            in 9..14 -> InstarStage.INSTAR_3
            in 15..20 -> InstarStage.INSTAR_4
            in 21..28 -> InstarStage.INSTAR_5
            else -> InstarStage.UNKNOWN
        }
    }

    fun generateAdvice(stage: InstarStage, temp: Float, humidity: Float): AdviceResult {
        var isTempHigh = false
        var isTempLow = false
        var isHumHigh = false
        var isHumLow = false

        when (stage) {
            InstarStage.INSTAR_1 -> {
                if (temp > 28f) isTempHigh = true else if (temp < 26f) isTempLow = true
                if (humidity > 90f) isHumHigh = true else if (humidity < 85f) isHumLow = true
            }
            InstarStage.INSTAR_2 -> {
                if (temp > 27f) isTempHigh = true else if (temp < 25f) isTempLow = true
                if (humidity > 85f) isHumHigh = true else if (humidity < 80f) isHumLow = true
            }
            InstarStage.INSTAR_3 -> {
                if (temp > 26f) isTempHigh = true else if (temp < 24f) isTempLow = true
                if (humidity > 80f) isHumHigh = true else if (humidity < 75f) isHumLow = true
            }
            InstarStage.INSTAR_4 -> {
                if (temp > 25f) isTempHigh = true else if (temp < 23f) isTempLow = true
                if (humidity > 75f) isHumHigh = true else if (humidity < 70f) isHumLow = true
            }
            InstarStage.INSTAR_5 -> {
                if (temp > 24f) isTempHigh = true else if (temp < 22f) isTempLow = true
                if (humidity > 70f) isHumHigh = true else if (humidity < 65f) isHumLow = true
            }
            InstarStage.UNKNOWN -> {
                return AdviceResult("Cannot determine advice for unknown stage.", "Orange")
            }
        }

        val adviceList = mutableListOf<String>()
        var safetyLevel = "Green"

        if (isTempHigh) {
            adviceList.add("Temperature is too high. Use fans or improve airflow. Reduce direct sunlight exposure.")
            safetyLevel = "Red"
        }
        if (isTempLow) {
            adviceList.add("Temperature is too low. Close openings during night. Maintain warmer room conditions.")
            if (safetyLevel == "Green") safetyLevel = "Orange"
        }
        if (isHumHigh) {
            adviceList.add("Humidity is too high. Open windows for ventilation. Avoid excess water spraying. Spread dry gunny bags.")
            safetyLevel = "Red"
        }
        if (isHumLow) {
            adviceList.add("Humidity is too low. Spray light water mist. Increase moisture near trays.")
            if (safetyLevel == "Green") safetyLevel = "Orange"
        }

        if (adviceList.isEmpty()) {
            return AdviceResult("Climate conditions are safe for healthy cocoon growth.", "Green")
        }

        return AdviceResult(adviceList.joinToString(" "), safetyLevel)
    }
}
