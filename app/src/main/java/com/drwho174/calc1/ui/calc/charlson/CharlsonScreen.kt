package com.drwho174.calc1.ui.calc.charlson

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.drwho174.calc1.R
import com.drwho174.calc1.domain.CharlsonCondition
import com.drwho174.calc1.domain.CharlsonInput
import com.drwho174.calc1.domain.CharlsonSeverity
import com.drwho174.calc1.domain.DiabetesSeverity
import com.drwho174.calc1.domain.LiverSeverity
import com.drwho174.calc1.domain.TumorSeverity
import com.drwho174.calc1.domain.charlsonIndex
import com.drwho174.calc1.domain.charlsonSeverity
import com.drwho174.calc1.domain.charlsonTenYearSurvival
import com.drwho174.calc1.ui.common.format
import com.drwho174.calc1.ui.common.pointsLabel
import com.drwho174.calc1.ui.common.toNumberOrNull
import com.drwho174.calc1.ui.components.BottomResultBar
import com.drwho174.calc1.ui.components.ChoiceGroup
import com.drwho174.calc1.ui.components.ExplainedCheckboxRow
import com.drwho174.calc1.ui.components.ExplainedGroupTitle
import com.drwho174.calc1.ui.components.NumberField
import com.drwho174.calc1.ui.components.ResultTone
import com.drwho174.calc1.ui.components.RiskBadge
import com.drwho174.calc1.ui.theme.Calc1Theme

/** Строка критерия: состояние, название и пояснение. */
private data class ConditionRow(
    val condition: CharlsonCondition,
    @StringRes val labelRes: Int,
    @StringRes val infoRes: Int,
)

private val conditionRows: Map<CharlsonCondition, ConditionRow> = listOf(
    ConditionRow(
        CharlsonCondition.MYOCARDIAL_INFARCTION,
        R.string.charlson_myocardial_infarction,
        R.string.charlson_myocardial_infarction_info,
    ),
    ConditionRow(
        CharlsonCondition.HEART_FAILURE,
        R.string.charlson_heart_failure,
        R.string.charlson_heart_failure_info,
    ),
    ConditionRow(
        CharlsonCondition.PERIPHERAL_VASCULAR_DISEASE,
        R.string.charlson_peripheral_vascular,
        R.string.charlson_peripheral_vascular_info,
    ),
    ConditionRow(
        CharlsonCondition.CEREBROVASCULAR_DISEASE,
        R.string.charlson_cerebrovascular,
        R.string.charlson_cerebrovascular_info,
    ),
    ConditionRow(
        CharlsonCondition.DEMENTIA,
        R.string.charlson_dementia,
        R.string.charlson_dementia_info,
    ),
    ConditionRow(
        CharlsonCondition.CHRONIC_PULMONARY_DISEASE,
        R.string.charlson_pulmonary,
        R.string.charlson_pulmonary_info,
    ),
    ConditionRow(
        CharlsonCondition.CONNECTIVE_TISSUE_DISEASE,
        R.string.charlson_connective_tissue,
        R.string.charlson_connective_tissue_info,
    ),
    ConditionRow(
        CharlsonCondition.PEPTIC_ULCER_DISEASE,
        R.string.charlson_ulcer,
        R.string.charlson_ulcer_info,
    ),
    ConditionRow(
        CharlsonCondition.HEMIPLEGIA,
        R.string.charlson_hemiplegia,
        R.string.charlson_hemiplegia_info,
    ),
    ConditionRow(
        CharlsonCondition.MODERATE_RENAL_DISEASE,
        R.string.charlson_renal,
        R.string.charlson_renal_info,
    ),
    ConditionRow(
        CharlsonCondition.LEUKEMIA,
        R.string.charlson_leukemia,
        R.string.charlson_leukemia_info,
    ),
    ConditionRow(
        CharlsonCondition.LYMPHOMA,
        R.string.charlson_lymphoma,
        R.string.charlson_lymphoma_info,
    ),
    ConditionRow(
        CharlsonCondition.AIDS,
        R.string.charlson_aids,
        R.string.charlson_aids_info,
    ),
).associateBy { it.condition }

/**
 * Шкала коморбидности Чарлсона: 13 независимых состояний, три градации
 * (диабет, печень, опухоль), возрастная поправка и 10-летняя выживаемость.
 *
 * Градации показаны радиогруппами: в оригинальном индексе это одно состояние,
 * поэтому выбрать сразу «лёгкий» и «тяжёлый» вариант невозможно.
 * Веса в списке не показываются — только итог в нижней панели.
 */
@Composable
fun CharlsonScreen(modifier: Modifier = Modifier) {
    var age by rememberSaveable { mutableStateOf("") }
    var selectedNames by rememberSaveable { mutableStateOf(emptySet<String>()) }
    var diabetes by rememberSaveable { mutableStateOf(DiabetesSeverity.NONE) }
    var liver by rememberSaveable { mutableStateOf(LiverSeverity.NONE) }
    var tumor by rememberSaveable { mutableStateOf(TumorSeverity.NONE) }

    val ageYears = age.toNumberOrNull()
    val conditions = selectedNames.mapNotNullTo(LinkedHashSet()) { name ->
        CharlsonCondition.entries.firstOrNull { it.name == name }
    }
    val index = ageYears?.let {
        charlsonIndex(
            CharlsonInput(
                conditions = conditions,
                diabetes = diabetes,
                liver = liver,
                tumor = tumor,
                age = it.toInt(),
            )
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            NumberField(
                value = age,
                onValueChange = { age = it },
                label = stringResource(R.string.charlson_age),
                suffix = stringResource(R.string.unit_years),
                hintText = stringResource(R.string.charlson_age_info),
            )

            SectionTitle(
                titleRes = R.string.charlson_section_cardiovascular,
                infoRes = R.string.charlson_section_cardiovascular_info,
            )
            ConditionCheckbox(CharlsonCondition.MYOCARDIAL_INFARCTION, selectedNames) {
                selectedNames = it
            }
            ConditionCheckbox(CharlsonCondition.HEART_FAILURE, selectedNames) {
                selectedNames = it
            }
            ConditionCheckbox(CharlsonCondition.PERIPHERAL_VASCULAR_DISEASE, selectedNames) {
                selectedNames = it
            }
            ConditionCheckbox(CharlsonCondition.CEREBROVASCULAR_DISEASE, selectedNames) {
                selectedNames = it
            }

            SectionTitle(
                titleRes = R.string.charlson_section_neurology,
                infoRes = R.string.charlson_section_neurology_info,
            )
            ConditionCheckbox(CharlsonCondition.DEMENTIA, selectedNames) { selectedNames = it }
            ConditionCheckbox(CharlsonCondition.HEMIPLEGIA, selectedNames) { selectedNames = it }

            SectionTitle(
                titleRes = R.string.charlson_section_pulmonary,
                infoRes = R.string.charlson_section_pulmonary_info,
            )
            ConditionCheckbox(CharlsonCondition.CHRONIC_PULMONARY_DISEASE, selectedNames) {
                selectedNames = it
            }
            ConditionCheckbox(CharlsonCondition.CONNECTIVE_TISSUE_DISEASE, selectedNames) {
                selectedNames = it
            }

            SectionTitle(
                titleRes = R.string.charlson_section_liver,
                infoRes = R.string.charlson_section_liver_info,
            )
            ConditionCheckbox(CharlsonCondition.PEPTIC_ULCER_DISEASE, selectedNames) {
                selectedNames = it
            }
            ChoiceGroup(
                title = stringResource(R.string.charlson_liver_group),
                options = LiverSeverity.entries,
                selected = liver,
                onSelect = { liver = it },
                label = { stringResource(liverLabel(it)) },
            )

            SectionTitle(
                titleRes = R.string.charlson_section_renal,
                infoRes = R.string.charlson_section_renal_info,
            )
            ConditionCheckbox(CharlsonCondition.MODERATE_RENAL_DISEASE, selectedNames) {
                selectedNames = it
            }
            ChoiceGroup(
                title = stringResource(R.string.charlson_diabetes_group),
                options = DiabetesSeverity.entries,
                selected = diabetes,
                onSelect = { diabetes = it },
                label = { stringResource(diabetesLabel(it)) },
            )

            SectionTitle(
                titleRes = R.string.charlson_section_oncology,
                infoRes = R.string.charlson_section_oncology_info,
            )
            ChoiceGroup(
                title = stringResource(R.string.charlson_tumor_group),
                options = TumorSeverity.entries,
                selected = tumor,
                onSelect = { tumor = it },
                label = { stringResource(tumorLabel(it)) },
            )
            ConditionCheckbox(CharlsonCondition.LEUKEMIA, selectedNames) { selectedNames = it }
            ConditionCheckbox(CharlsonCondition.LYMPHOMA, selectedNames) { selectedNames = it }
            ConditionCheckbox(CharlsonCondition.AIDS, selectedNames) { selectedNames = it }

            // Место под закреплённую панель результата.
            Spacer(Modifier.height(160.dp))
        }

        val dash = "—"
        BottomResultBar(
            title = stringResource(R.string.name_charlson_score),
            value = index?.let { pointsLabel(it) } ?: dash,
            secondary = index?.let {
                stringResource(R.string.bar_ten_year_survival) +
                    " · " + charlsonTenYearSurvival(it).format(0) + " %"
            },
            risk = index?.let {
                val severity = charlsonSeverity(it)
                RiskBadge(
                    label = stringResource(charlsonRiskBadge(severity)),
                    tone = charlsonRiskTone(severity),
                )
            },
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}

/** Заголовок секции с пояснением и тонкой линией под ним. */
@Composable
private fun SectionTitle(
    @StringRes titleRes: Int,
    @StringRes infoRes: Int,
) {
    Column(modifier = Modifier.padding(top = 8.dp)) {
        ExplainedGroupTitle(
            title = stringResource(titleRes),
            explanation = stringResource(infoRes),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 2.dp)
                .height(1.dp)
                .background(MaterialTheme.colorScheme.outlineVariant),
        )
    }
}

@Composable
private fun ConditionCheckbox(
    condition: CharlsonCondition,
    selectedNames: Set<String>,
    onSelectionChange: (Set<String>) -> Unit,
) {
    val row = conditionRows.getValue(condition)
    ExplainedCheckboxRow(
        label = stringResource(row.labelRes),
        explanation = stringResource(row.infoRes),
        checked = condition.name in selectedNames,
        onCheckedChange = { checked ->
            onSelectionChange(
                if (checked) selectedNames + condition.name else selectedNames - condition.name
            )
        },
    )
}

private fun liverLabel(value: LiverSeverity): Int = when (value) {
    LiverSeverity.NONE -> R.string.charlson_liver_none
    LiverSeverity.MILD -> R.string.charlson_liver_mild
    LiverSeverity.MODERATE_SEVERE -> R.string.charlson_liver_severe
}

private fun diabetesLabel(value: DiabetesSeverity): Int = when (value) {
    DiabetesSeverity.NONE -> R.string.charlson_diabetes_none
    DiabetesSeverity.WITHOUT_END_ORGAN_DAMAGE -> R.string.charlson_diabetes_uncomplicated
    DiabetesSeverity.WITH_END_ORGAN_DAMAGE -> R.string.charlson_diabetes_severe
}

private fun tumorLabel(value: TumorSeverity): Int = when (value) {
    TumorSeverity.NONE -> R.string.charlson_tumor_none
    TumorSeverity.SOLID -> R.string.charlson_tumor_solid
    TumorSeverity.METASTATIC -> R.string.charlson_tumor_metastatic
}

private fun charlsonRiskBadge(severity: CharlsonSeverity): Int = when (severity) {
    CharlsonSeverity.LOW -> R.string.risk_badge_low
    CharlsonSeverity.MODERATE -> R.string.risk_badge_moderate
    CharlsonSeverity.HIGH -> R.string.risk_badge_high
}

private fun charlsonRiskTone(severity: CharlsonSeverity): ResultTone = when (severity) {
    CharlsonSeverity.LOW -> ResultTone.Positive
    CharlsonSeverity.MODERATE -> ResultTone.Neutral
    CharlsonSeverity.HIGH -> ResultTone.Negative
}

@Preview(showBackground = true)
@Composable
private fun CharlsonScreenPreview() {
    Calc1Theme {
        CharlsonScreen()
    }
}
