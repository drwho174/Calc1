package com.drwho174.calc1.domain

import org.junit.Assert.assertEquals
import org.junit.Test

private const val EPS = 1e-9

class BloodVolumeTest {

    private val height = 170.0
    private val weight = 70.0

    @Test
    fun `nadler returns millilitres for both sexes`() {
        assertEquals(4659.9797, nadlerMl(height, weight, isFemale = false), 1e-4)
        assertEquals(4248.4193, nadlerMl(height, weight, isFemale = true), 1e-4)
    }

    @Test
    fun `allen returns millilitres for both sexes`() {
        assertEquals(5168.721, allenMl(height, weight, isFemale = false), 1e-4)
        assertEquals(4299.982, allenMl(height, weight, isFemale = true), 1e-4)
    }

    @Test
    fun `body mass index and obesity threshold`() {
        assertEquals(24.221453287197235, bodyMassIndex(height, weight), EPS)
        assertEquals(OBESITY_BMI_THRESHOLD, bodyMassIndex(170.0, 86.7), 1e-9)
    }

    @Test
    fun `lemmens bernstein formula for obesity`() {
        assertEquals(5197.181101327911, lemmensBernsteinMl(170.0, 86.7), 1e-6)
    }

    @Test
    fun `adjusted ideal body weight and nadler with aibw`() {
        assertEquals(66.016, idealBodyMassKg(170.0, isFemale = false), EPS)
        assertEquals(71.187, adjustedIdealBodyWeightKg(170.0, 86.7, isFemale = false), EPS)
        assertEquals(67.812, adjustedIdealBodyWeightKg(170.0, 86.7, isFemale = true), EPS)
        assertEquals(4698.18923, nadlerAibwMl(170.0, 86.7, isFemale = false), 1e-4)
    }
}
