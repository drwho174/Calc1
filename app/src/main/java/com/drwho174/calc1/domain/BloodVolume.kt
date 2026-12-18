package com.drwho174.calc1.domain

import kotlin.math.pow
import kotlin.math.sqrt

/**
 * Объём циркулирующей крови (ОЦК / EBV).
 *
 * Формулы Nadler (1962) и Allen (1956) дают результат в литрах;
 * рост — в сантиметрах, вес — в килограммах.
 */

/** Порог ИМТ, начиная с которого показываются формулы для ожирения. */
const val OBESITY_BMI_THRESHOLD = 30.0

/** Индекс массы тела: вес (кг) / рост² (м). */
fun bodyMassIndex(heightCm: Double, weightKg: Double): Double {
    val heightM = heightCm / 100.0
    return weightKg / (heightM * heightM)
}

/** Nadler (1962), литры. */
fun nadlerLiters(heightCm: Double, weightKg: Double, isFemale: Boolean): Double {
    val heightM = heightCm / 100.0
    return if (isFemale) {
        0.3561 * heightM.pow(3) + 0.03308 * weightKg + 0.1833
    } else {
        0.3669 * heightM.pow(3) + 0.03219 * weightKg + 0.6041
    }
}

/** Allen (1956), литры. */
fun allenLiters(heightCm: Double, weightKg: Double, isFemale: Boolean): Double {
    val heightM = heightCm / 100.0
    return if (isFemale) {
        0.414 * heightM.pow(3) + 0.0328 * weightKg - 0.030
    } else {
        0.417 * heightM.pow(3) + 0.0450 * weightKg - 0.030
    }
}

/** Nadler (1962), миллилитры. */
fun nadlerMl(heightCm: Double, weightKg: Double, isFemale: Boolean): Double =
    nadlerLiters(heightCm, weightKg, isFemale) * 1000.0

/** Allen (1956), миллилитры. */
fun allenMl(heightCm: Double, weightKg: Double, isFemale: Boolean): Double =
    allenLiters(heightCm, weightKg, isFemale) * 1000.0

/**
 * Lemmens–Bernstein–Brodsky (2006), миллилитры.
 *
 * `BV(мл) = 70 · вес / √(BMI / 22)`.
 */
fun lemmensBernsteinMl(heightCm: Double, weightKg: Double): Double {
    val bmi = bodyMassIndex(heightCm, weightKg)
    return 70.0 * weightKg / sqrt(bmi / 22.0)
}

/** Скорректированная идеальная масса тела: IBW + 0.25·(фактический вес − IBW). */
fun adjustedIdealBodyWeightKg(heightCm: Double, weightKg: Double, isFemale: Boolean): Double {
    val ibw = idealBodyMassKg(heightCm, isFemale)
    return ibw + 0.25 * (weightKg - ibw)
}

/** Nadler (1962) с AIBW — для пациентов с ожирением, миллилитры. */
fun nadlerAibwMl(heightCm: Double, weightKg: Double, isFemale: Boolean): Double =
    nadlerMl(heightCm, adjustedIdealBodyWeightKg(heightCm, weightKg, isFemale), isFemale)
