package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * The GradientColorPalette class is a color palette strategy which computes a gradient
 * between two colors, based on the ratio between the number of iterations performed and
 * the maximum number of iterations.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
public class GradientColorPalette implements IColorPalette {

    /**
     * The color at the beginning of the gradient (for 0 iteration).
     */
    private final Color startColor;

    /**
     * The color at the end of the gradient (for the maximum number of iterations).
     */
    private final Color endColor;

    /**
     * Creates a new GradientColorPalette.
     *
     * @param startColor The color at the beginning of the gradient.
     * @param endColor The color at the end of the gradient.
     */
    public GradientColorPalette(Color startColor, Color endColor) {
        this.startColor = startColor;
        this.endColor = endColor;
    }

    /**
     * Determines the color corresponding to a given number of iterations, using the
     * formula {@code r = r1 + p * (r2 - r1)} for each component, where {@code p} is the
     * ratio between the number of iterations and the maximum number of iterations.
     *
     * @param nbIterations The number of iterations performed.
     * @param maxIterations The maximum number of iterations allowed.
     *
     * @return The color corresponding to the given number of iterations.
     */
    @Override
    public Color getColor(int nbIterations, int maxIterations) {
        double p = (double) nbIterations / maxIterations;

        int red = (int) (startColor.getRed() + p * (endColor.getRed() - startColor.getRed()));
        int green = (int) (startColor.getGreen() + p * (endColor.getGreen() - startColor.getGreen()));
        int blue = (int) (startColor.getBlue() + p * (endColor.getBlue() - startColor.getBlue()));

        return new Color(red, green, blue);
    }

}
