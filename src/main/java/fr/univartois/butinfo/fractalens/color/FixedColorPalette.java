package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * The FixedColorPalette class is a color palette strategy using a fixed list of colors:
 * each number of iterations is associated with one color of the list.
 *
 * @author Aya Khemmou
 *
 * @version 0.1.0
 */
public class FixedColorPalette implements IColorPalette {

    /**
     * The colors used by this palette.
     */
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

    /**
     * Creates a new FixedColorPalette.
     */
    public FixedColorPalette() {
        // nothing to initialize
    }

    /**
     * Gives the color to use for a pixel, based on the number of iterations performed.
     *
     * @param iterations The number of iterations performed.
     * @param maxIterations The maximum number of iterations.
     *
     * @return The color of the pixel.
     */
    @Override
    public Color getColor(int iterations, int maxIterations) {
        if (iterations >= maxIterations) {
            return Color.BLACK;
        }

        return COLORS[iterations % COLORS.length];
    }
}