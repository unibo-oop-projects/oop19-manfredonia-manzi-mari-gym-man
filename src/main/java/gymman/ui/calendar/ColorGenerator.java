package gymman.ui.calendar;

import javafx.scene.paint.Color;

public class ColorGenerator {
    private ColorGenerator() {}

    public static Color colorFrom(int hash) {
        return Color.hsb((hash + Integer.MAX_VALUE) / (Integer.MAX_VALUE * 2) * 360, 0.50, 0.70);
    }
}