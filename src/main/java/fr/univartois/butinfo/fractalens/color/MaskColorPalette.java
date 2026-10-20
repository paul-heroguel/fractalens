package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * Decorator for {@link IColorPalette} that filters specific color channels.
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
public class MaskColorPalette implements IColorPalette {

    /**
     * The underlying color palette to decorate.
     */
    private final IColorPalette palette;

    /**
     * Flags indicating whether to keep red, green, and blue components.
     */
    private final boolean keepRed;
    private final boolean keepGreen;
    private final boolean keepBlue;

    /**
     * Constructs a new MaskColorPalette decorator.
     *
     * @param palette The palette to decorate.
     * @param keepRed Whether to retain the red component.
     * @param keepGreen Whether to retain the green component.
     * @param keepBlue Whether to retain the blue component.
     */
    public MaskColorPalette(IColorPalette palette, boolean keepRed, boolean keepGreen, boolean keepBlue) {
        this.palette = palette;
        this.keepRed = keepRed;
        this.keepGreen = keepGreen;
        this.keepBlue = keepBlue;
    }

    @Override
    public Color getColor(int iterations, int maxIterations) {
        Color originalColor = palette.getColor(iterations, maxIterations);

        int red = keepRed ? originalColor.getRed() : 0;
        int green = keepGreen ? originalColor.getGreen() : 0;
        int blue = keepBlue ? originalColor.getBlue() : 0;

        return new Color(red, green, blue);
    }
}