package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * Strategy implementing a fixed color palette for fractal rendering.
 */
public class FixedColorPalette implements IColorPalette {

    private static final Color[] COLORS = {
            Color.WHITE,
            Color.PINK,
            Color.MAGENTA,
            Color.BLUE,
            Color.CYAN,
            Color.YELLOW,
            Color.ORANGE,
            Color.RED,
            Color.BLACK
    };

    @Override
    public Color getColor(int iterations, int maxIterations) {
        if (iterations >= maxIterations) {
            return Color.BLACK;
        }

        return COLORS[iterations % COLORS.length];
    }
}