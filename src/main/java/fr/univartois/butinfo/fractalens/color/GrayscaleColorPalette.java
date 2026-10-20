package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * Strategy implementing a grayscale color palette for fractal rendering.
 */
public class GrayscaleColorPalette implements IColorPalette {

    @Override
    public Color getColor(int nbIterations, int maxIterations) {
        if (nbIterations >= maxIterations) {
            return Color.BLACK;
        }
        float ratio = (float) nbIterations / maxIterations;
        return new Color(1-ratio, 1-ratio, 1-ratio);
    }
}