package com.fanok.audiobooks.activity;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CarModeActivityTest {

    @Test
    public void theSpeedButtonGoesThroughItsSpeedsInTurnAndStartsOverAfterTheLast() {
        assertEquals(1.25f, CarModeActivity.speedAfter(1f), 0f);
        assertEquals(1.5f, CarModeActivity.speedAfter(1.25f), 0f);
        assertEquals(2f, CarModeActivity.speedAfter(1.75f), 0f);
        assertEquals(1f, CarModeActivity.speedAfter(2f), 0f);
    }

    @Test
    public void aSpeedBetweenTheStepsGoesToTheNextAboveAndOneOutsideToTheFirst() {
        assertEquals(1.5f, CarModeActivity.speedAfter(1.3f), 0f);
        assertEquals(1f, CarModeActivity.speedAfter(0.75f), 0f);
        assertEquals(1f, CarModeActivity.speedAfter(2.5f), 0f);
        assertEquals(1.25f, CarModeActivity.speedAfter(1.001f), 0f); // float rounding counts as on the step
    }
}
