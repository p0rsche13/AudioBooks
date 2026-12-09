package com.fanok.audiobooks.util;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class SpeedStepsTest {

    @Test
    public void aTapGoesThroughTheSpeedsInTurnAndStartsOverAfterTheLast() {
        assertEquals(1.25f, SpeedSteps.after(1f), 0f);
        assertEquals(1.5f, SpeedSteps.after(1.25f), 0f);
        assertEquals(2f, SpeedSteps.after(1.75f), 0f);
        assertEquals(1f, SpeedSteps.after(2f), 0f);
    }

    @Test
    public void aSpeedBetweenTheStepsGoesToTheNextAboveAndOneOutsideToTheFirst() {
        assertEquals(1.5f, SpeedSteps.after(1.3f), 0f);
        assertEquals(1f, SpeedSteps.after(0.75f), 0f);
        assertEquals(1f, SpeedSteps.after(2.5f), 0f);
        assertEquals(1.25f, SpeedSteps.after(1.001f), 0f); // float rounding counts as on the step
    }

    @Test
    public void aSpeedSetElsewhereShowsAsTheNearestStep() {
        assertEquals(0, SpeedSteps.nearest(0.5f));
        assertEquals(1, SpeedSteps.nearest(1.2f));
        assertEquals(2, SpeedSteps.nearest(1.6f));
        assertEquals(4, SpeedSteps.nearest(3f));
    }
}
