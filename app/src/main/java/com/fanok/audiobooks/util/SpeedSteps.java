package com.fanok.audiobooks.util;

import androidx.annotation.DrawableRes;
import com.fanok.audiobooks.R;

/**
 * The speeds a one-tap speed button goes through («Режим авто», Android Auto): 1× to 2× by quarters, then 1× again.
 */
public final class SpeedSteps {

    /** In turn; a speed between them goes to the next above. */
    public static final float[] SPEEDS = {1f, 1.25f, 1.5f, 1.75f, 2f};

    /** The icons showing {@link #SPEEDS}, index for index. */
    @DrawableRes
    private static final int[] ICONS = {R.drawable.ic_notification_speed_100, R.drawable.ic_notification_speed_125,
            R.drawable.ic_notification_speed_150, R.drawable.ic_notification_speed_175,
            R.drawable.ic_notification_speed_200};

    private SpeedSteps() {
    }

    /**
     * The first of {@link #SPEEDS} above {@code speed} (float rounding counts as on the step); past the last, the
     * first.
     */
    public static float after(float speed) {
        for (float step : SPEEDS) {
            if (step > speed + 0.01f) {
                return step;
            }
        }
        return SPEEDS[0];
    }

    /** The index of the step nearest {@code speed}: a speed set elsewhere (the dialog) shows as the closest one. */
    public static int nearest(float speed) {
        int best = 0;
        for (int i = 1; i < SPEEDS.length; i++) {
            if (Math.abs(SPEEDS[i] - speed) < Math.abs(SPEEDS[best] - speed)) {
                best = i;
            }
        }
        return best;
    }

    /** The icon of the step nearest {@code speed} (Android Auto's speed button). */
    @DrawableRes
    public static int icon(float speed) {
        return ICONS[nearest(speed)];
    }
}
