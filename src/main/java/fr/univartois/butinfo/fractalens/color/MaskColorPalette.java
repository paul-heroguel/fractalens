package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * The MaskColorPalette class is a decorator keeping only some components (red, green
 * and/or blue) of the colors given by another color palette.
 *
 * @author Aissa Bezzaouya
 *
 * @version 0.1.0
 */
public class MaskColorPalette implements IColorPalette {

    /**
     * The color palette to decorate.
     */
    private final IColorPalette palette;

    /**
     * Whether the red component is kept.
     */
    private final boolean keepRed;

    /**
     * Whether the green component is kept.
     */
    private final boolean keepGreen;

    /**
     * Whether the blue component is kept.
     */
    private final boolean keepBlue;

    /**
     * Creates a new MaskColorPalette.
     *
     * @param palette The color palette to decorate.
     * @param keepRed Whether the red component is kept.
     * @param keepGreen Whether the green component is kept.
     * @param keepBlue Whether the blue component is kept.
     */
    public MaskColorPalette(IColorPalette palette, boolean keepRed, boolean keepGreen, boolean keepBlue) {
        this.palette = palette;
        this.keepRed = keepRed;
        this.keepGreen = keepGreen;
        this.keepBlue = keepBlue;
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
        Color originalColor = palette.getColor(iterations, maxIterations);

        int red = keepRed ? originalColor.getRed() : 0;
        int green = keepGreen ? originalColor.getGreen() : 0;
        int blue = keepBlue ? originalColor.getBlue() : 0;

        return new Color(red, green, blue);
    }
}