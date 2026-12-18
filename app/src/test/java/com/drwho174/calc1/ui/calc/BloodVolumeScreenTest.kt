package com.drwho174.calc1.ui.calc

import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performTextInput
import com.drwho174.calc1.ui.calc.bloodvolume.BloodVolumeScreen
import com.drwho174.calc1.ui.theme.Calc1Theme
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "ru-w411dp-h891dp-xhdpi")
class BloodVolumeScreenTest {

    @get:Rule
    val compose = createComposeRule()

    @Test
    fun normalWeight_showsNadlerAndAllenWithoutObesityBlock() {
        compose.setContent { Calc1Theme { BloodVolumeScreen() } }

        // Порядок полей: рост, вес.
        compose.onAllNodes(hasSetTextAction())[0].performTextInput("170")
        compose.onAllNodes(hasSetTextAction())[1].performTextInput("70")
        compose.waitForIdle()

        compose.onNodeWithText("Nadler, мл").assertExists()
        compose.onNodeWithText("4660").assertExists()
        compose.onNodeWithText("Allen, мл").assertExists()
        compose.onNodeWithText("5169").assertExists()
        compose.onNodeWithText("24,2").assertExists()
        compose.onNodeWithText("Ожирение (ИМТ ≥ 30)").assertDoesNotExist()
        compose.onRoot().captureRoboImage("src/test/screenshots/calc_blood_volume.png")
    }

    @Test
    fun obesity_showsLemmensAndNadlerAibw() {
        compose.setContent { Calc1Theme { BloodVolumeScreen() } }

        compose.onAllNodes(hasSetTextAction())[0].performTextInput("170")
        compose.onAllNodes(hasSetTextAction())[1].performTextInput("86.7")
        compose.waitForIdle()

        compose.onNodeWithText("Ожирение (ИМТ ≥ 30)").assertExists()
        compose.onNodeWithText("Lemmens–Bernstein, мл").assertExists()
        compose.onNodeWithText("5197").assertExists()
        compose.onNodeWithText("Nadler (AIBW), мл").assertExists()
        compose.onNodeWithText("4698").assertExists()
        compose.onRoot().captureRoboImage("src/test/screenshots/calc_blood_volume_obesity.png")
    }
}
