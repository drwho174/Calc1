package com.drwho174.calc1.domain

/**
 * Индекс Эль-Ганзури (el-Ganzouri AR et al., 1996) — предоперационная оценка
 * риска трудной интубации по семи доступным критериям.
 *
 * Сумма — от 0 до 12 баллов.
 */
enum class MallampatiClass(val points: Int) { FIRST(0), SECOND(1), THIRD(2), FOURTH(2) }

enum class ThyromentalDistance(val points: Int) { AT_LEAST_SIX_HALF(0), FROM_SIX(1), BELOW_SIX(2) }

enum class MouthOpening(val points: Int) { AT_LEAST_FOUR(0), BELOW_FOUR(1) }

enum class NeckMovement(val points: Int) { ABOVE_NINETY(0), FROM_EIGHTY(1), BELOW_EIGHTY(2) }

enum class Prognathia(val points: Int) { POSSIBLE(0), IMPOSSIBLE(1) }

enum class BodyWeightBand(val points: Int) { BELOW_NINETY(0), FROM_NINETY_TO_110(1), ABOVE_110(2) }

enum class DifficultIntubationHistory(val points: Int) { NONE(0), QUESTIONABLE(1), DEFINITE(2) }

data class ElGanzouriInput(
    val mallampati: MallampatiClass = MallampatiClass.FIRST,
    val thyromental: ThyromentalDistance = ThyromentalDistance.AT_LEAST_SIX_HALF,
    val mouthOpening: MouthOpening = MouthOpening.AT_LEAST_FOUR,
    val neckMovement: NeckMovement = NeckMovement.ABOVE_NINETY,
    val prognathia: Prognathia = Prognathia.POSSIBLE,
    val weight: BodyWeightBand = BodyWeightBand.BELOW_NINETY,
    val difficultIntubation: DifficultIntubationHistory = DifficultIntubationHistory.NONE,
)

/** Сумма баллов риска трудной интубации, 0–12. */
fun elGanzouriScore(input: ElGanzouriInput): Int =
    input.mallampati.points +
        input.thyromental.points +
        input.mouthOpening.points +
        input.neckMovement.points +
        input.prognathia.points +
        input.weight.points +
        input.difficultIntubation.points

/** Класс риска: 0–3 низкий, 4–7 средний, 8 и выше высокий. */
enum class AirwayRiskClass { LOW, MODERATE, HIGH }

fun elGanzouriRiskClass(score: Int): AirwayRiskClass = when {
    score <= 3 -> AirwayRiskClass.LOW
    score <= 7 -> AirwayRiskClass.MODERATE
    else -> AirwayRiskClass.HIGH
}
