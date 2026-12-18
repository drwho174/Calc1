package com.drwho174.calc1.domain

/**
 * Расчёт гемоглобина на перфузии по Allen и Nadler.
 *
 * Объёмы крови берутся из общих формул [allenLiters] и [nadlerLiters]
 * (BloodVolume.kt), коэффициенты — из оригинальных публикаций.
 */
data class HbPerfusionInput(
    val heightCm: Double,
    val weightKg: Double,
    val isFemale: Boolean,
    /** Исходный гемоглобин, г/л. */
    val hemoglobinGPerL: Double,
    /** Инфузия, мл. */
    val infusionMl: Double,
    /** Эксфузия, мл. */
    val exfusionMl: Double,
    /** Диурез, мл. */
    val diuresisMl: Double,
    /** Забор на ИК, мл. */
    val cpbExfusionMl: Double,
    /** Прайм, мл. */
    val primeMl: Double,
)

data class HbPerfusionResult(
    val beforeCpbAllen: Double,
    val afterCpbAllen: Double,
    val beforeCpbNadler: Double,
    val afterCpbNadler: Double,
)

fun calculateHbPerfusion(input: HbPerfusionInput): HbPerfusionResult {
    fun allen(): Double = allenLiters(input.heightCm, input.weightKg, input.isFemale)

    fun nadler(): Double = nadlerLiters(input.heightCm, input.weightKg, input.isFemale)

    fun pair(circulatingBloodVolume: Double): Pair<Double, Double> {
        val exfusedHb = input.hemoglobinGPerL * input.exfusionMl / 1000
        val totalHb = input.hemoglobinGPerL * circulatingBloodVolume
        val balance = circulatingBloodVolume -
            input.exfusionMl / 1000 -
            input.diuresisMl / 1000 +
            input.infusionMl / 1000

        val beforeCpb = (totalHb - exfusedHb) / balance
        val cpbExfusedHb = beforeCpb * input.cpbExfusionMl / 1000
        val afterCpb =
            (totalHb - cpbExfusedHb - exfusedHb) /
                (balance - input.cpbExfusionMl / 1000 + input.primeMl / 1000)

        return beforeCpb to afterCpb
    }

    val (beforeAllen, afterAllen) = pair(allen())
    val (beforeNadler, afterNadler) = pair(nadler())

    return HbPerfusionResult(
        beforeCpbAllen = beforeAllen,
        afterCpbAllen = afterAllen,
        beforeCpbNadler = beforeNadler,
        afterCpbNadler = afterNadler,
    )
}
