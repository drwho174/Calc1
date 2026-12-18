package com.drwho174.calc1.ui.calc.bloodvolume

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.drwho174.calc1.R
import com.drwho174.calc1.domain.OBESITY_BMI_THRESHOLD
import com.drwho174.calc1.domain.allenMl
import com.drwho174.calc1.domain.bodyMassIndex
import com.drwho174.calc1.domain.lemmensBernsteinMl
import com.drwho174.calc1.domain.nadlerAibwMl
import com.drwho174.calc1.domain.nadlerMl
import com.drwho174.calc1.ui.common.format
import com.drwho174.calc1.ui.common.toNumberOrNull
import com.drwho174.calc1.ui.components.ChoiceGroup
import com.drwho174.calc1.ui.components.NumberField
import com.drwho174.calc1.ui.components.ResultCard
import com.drwho174.calc1.ui.theme.Calc1Theme

/**
 * Объём циркулирующей крови (ОЦК / EBV).
 *
 * Две базовые формулы (Nadler и Allen) рассчитаны на нормальный вес.
 * При ИМТ ≥ 30 дополнительно показываются Lemmens–Bernstein и Nadler с AIBW.
 */
@Composable
fun BloodVolumeScreen(modifier: Modifier = Modifier) {
    var height by rememberSaveable { mutableStateOf("") }
    var weight by rememberSaveable { mutableStateOf("") }
    var isFemale by rememberSaveable { mutableStateOf(false) }

    val heightCm = height.toNumberOrNull()
    val weightKg = weight.toNumberOrNull()

    val bmi: Double? = heightCm?.let { h ->
        weightKg?.let { w ->
            if (h > 0.0 && w > 0.0) bodyMassIndex(h, w) else null
        }
    }
    val nadler: Double? = heightCm?.let { h ->
        weightKg?.let { w ->
            if (h > 0.0 && w > 0.0) nadlerMl(h, w, isFemale) else null
        }
    }
    val allen: Double? = heightCm?.let { h ->
        weightKg?.let { w ->
            if (h > 0.0 && w > 0.0) allenMl(h, w, isFemale) else null
        }
    }

    val isObese = bmi != null && bmi >= OBESITY_BMI_THRESHOLD
    val lemmens: Double? = if (heightCm != null && weightKg != null && isObese) {
        lemmensBernsteinMl(heightCm, weightKg)
    } else {
        null
    }
    val nadlerAibw: Double? = if (heightCm != null && weightKg != null && isObese) {
        nadlerAibwMl(heightCm, weightKg, isFemale)
    } else {
        null
    }

    val maleLabel = stringResource(R.string.Male)
    val femaleLabel = stringResource(R.string.Female)
    val ml = stringResource(R.string.unit_ml)
    val bmiTitle = stringResource(
        R.string.result_with_unit,
        stringResource(R.string.blood_volume_bmi),
        stringResource(R.string.unit_kg_m2),
    )
    val nadlerTitle = stringResource(
        R.string.result_with_unit,
        stringResource(R.string.blood_volume_nadler),
        ml,
    )
    val allenTitle = stringResource(
        R.string.result_with_unit,
        stringResource(R.string.blood_volume_allen),
        ml,
    )
    val lemmensTitle = stringResource(
        R.string.result_with_unit,
        stringResource(R.string.blood_volume_lemmens),
        ml,
    )
    val nadlerAibwTitle = stringResource(
        R.string.result_with_unit,
        stringResource(R.string.blood_volume_nadler_aibw),
        ml,
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        ChoiceGroup(
            title = stringResource(R.string.Sex),
            options = listOf(false, true),
            selected = isFemale,
            onSelect = { isFemale = it },
            label = { female -> if (female) femaleLabel else maleLabel },
            horizontal = true,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            NumberField(
                value = height,
                onValueChange = { height = it },
                label = stringResource(R.string.name_Height),
                suffix = stringResource(R.string.unit_cm),
                modifier = Modifier.weight(1f),
            )
            NumberField(
                value = weight,
                onValueChange = { weight = it },
                label = stringResource(R.string.name_Weight),
                suffix = stringResource(R.string.unit_kg),
                modifier = Modifier.weight(1f),
            )
        }

        // Карточки видны всегда: до ввода в них стоит прочерк.
        ResultCard(title = bmiTitle, value = bmi?.format(1) ?: "—")
        ResultCard(title = nadlerTitle, value = nadler?.format(0) ?: "—")
        ResultCard(title = allenTitle, value = allen?.format(0) ?: "—")

        if (isObese) {
            Text(
                text = stringResource(R.string.blood_volume_obesity_title),
                style = MaterialTheme.typography.titleMedium,
            )
            ResultCard(title = lemmensTitle, value = lemmens?.format(0) ?: "—")
            ResultCard(title = nadlerAibwTitle, value = nadlerAibw?.format(0) ?: "—")
            Text(
                text = stringResource(R.string.blood_volume_obesity_hint),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BloodVolumeScreenPreview() {
    Calc1Theme {
        BloodVolumeScreen()
    }
}
