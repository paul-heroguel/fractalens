package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * The InvertedColorPaletteDecorator class is a decorator inverting the colors given
 * by another color palette (each component c becomes 255 - c).
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
public class InvertedColorPaletteDecorator implements IColorPalette {

    /**
     * The color palette whose colors are inverted.
     */
    private final IColorPalette decoratedPalette;

    /**
     * Creates a new InvertedColorPaletteDecorator.
     *
     * @param decoratedPalette The color palette whose colors are inverted.
     */
    public InvertedColorPaletteDecorator(IColorPalette decoratedPalette) {
        this.decoratedPalette = decoratedPalette;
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
        Color baseColor = decoratedPalette.getColor(nbIterations, maxIterations);
        int invertedRed = 255 - baseColor.getRed();
        int invertedGreen = 255 - baseColor.getGreen();
        int invertedBlue = 255 - baseColor.getBlue();
        return new Color(invertedRed, invertedGreen, invertedBlue, baseColor.getAlpha());
    }
}