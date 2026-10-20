package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * Decorator that inverts the colors returned by another color palette strategy.
 */
public class InvertedColorPaletteDecorator implements IColorPalette {

    private final IColorPalette decoratedPalette;

    /**
     * Constructs an inverted color palette decorator.
     *
     * @param decoratedPalette The color palette to invert.
     */
    public InvertedColorPaletteDecorator(IColorPalette decoratedPalette) {
        this.decoratedPalette = decoratedPalette;
    }

    @Override
    public Color getColor(int nbIterations, int maxIterations) {
        Color baseColor = decoratedPalette.getColor(nbIterations, maxIterations);
        int invertedRed = 255 - baseColor.getRed();
        int invertedGreen = 255 - baseColor.getGreen();
        int invertedBlue = 255 - baseColor.getBlue();
        return new Color(invertedRed, invertedGreen, invertedBlue, baseColor.getAlpha());
    }
}