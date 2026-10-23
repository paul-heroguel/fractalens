package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * The GrayscaleColorPalette class is a color palette strategy giving gray levels:
 * the more iterations are performed, the darker the color is.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
public class GrayscaleColorPalette implements IColorPalette {

    /**
     * Creates a new GrayscaleColorPalette.
     */
    public GrayscaleColorPalette() {
        // nothing to initialize
    }

    /**
     * Gives the color to use for a pixel, based on the number of iterations performed.
     *
     * @param nbIterations The number of iterations performed.
     * @param maxIterations The maximum number of iterations.
     *
     * @return The color of the pixel.
     */
    @Override
    public Color getColor(int nbIterations, int maxIterations) {
        if (nbIterations >= maxIterations) {
            return Color.BLACK;
        }
        float ratio = (float) nbIterations / maxIterations;
        return new Color(1-ratio, 1-ratio, 1-ratio);
    }
}