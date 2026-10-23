package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;
import java.util.function.Function;

/**
 * The ColorPalette enumeration lists the predefined color palettes of the library,
 * so that they can be easily chosen by their name.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
public enum ColorPalette {
    /**
     * Classic grayscale.
     */
    GRAYSCALE(maxIter -> new GrayscaleColorPalette()),

    /**
     * Inverted grayscale.
     */
    INVERTED_GRAYSCALE(maxIter -> new InvertedColorPaletteDecorator(new GrayscaleColorPalette())),

    /**
     * Gradient from red to yellow.
     */
    FIRE_GRADIENT(maxIter -> new GradientColorPalette(Color.RED, Color.YELLOW)),

    /**
     * Gradient from dark blue to cyan.
     */
    OCEAN_GRADIENT(maxIter -> new GradientColorPalette(new Color(0, 0, 128), Color.CYAN)),

    /**
     * Gradient from purple to magenta.
     */
    NEON_GRADIENT(maxIter -> new GradientColorPalette(new Color(75, 0, 130), Color.MAGENTA)),

    /**
     * Red mask on a gradient.
     */
    RED_MASK(maxIter -> new MaskColorPalette(new GradientColorPalette(Color.BLACK, Color.WHITE), true, false, false)),

    /**
     * Green mask on a gradient.
     */
    GREEN_MASK(maxIter -> new MaskColorPalette(new GradientColorPalette(Color.BLACK, Color.WHITE), false, true, false)),

    /**
     * Blue mask on a gradient.
     */
    BLUE_MASK(maxIter -> new MaskColorPalette(new GradientColorPalette(Color.BLACK, Color.WHITE), false, false, true)),

    /**
     * Palette with fixed colors.
     */
    FIXED_PALETTE(maxIter -> new FixedColorPalette()),

    /**
     * Inverted gradient from green to yellow.
     */
    INVERTED_NATURE(maxIter -> new InvertedColorPaletteDecorator(
            new GradientColorPalette(Color.GREEN, Color.YELLOW)
    )),

    /**
     * Gradient from light yellow to dark purple.
     */
    SUNSET_GRADIENT(maxIter -> new GradientColorPalette(
            new Color(255, 220, 100), new Color(100, 20, 120))),

    /**
     * Gradient from dark blue to pink.
     */
    PINK_GRADIENT(maxIter -> new GradientColorPalette(
            new Color(20, 20, 80), new Color(255, 100, 180))),

    /**
     * Colors in a loop, from copper to ice blue, with black inside the fractal.
     */
    COPPER_ICE(maxIter -> new CosineColorPalette(40, 0.10, 0.20));

    /**
     * The function creating the color palette from the maximum number of iterations.
     */
    private final Function<Integer, IColorPalette> factory;

    /**
     * Creates a new ColorPalette.
     *
     * @param factory The function creating the color palette from the maximum number of
     *        iterations.
     */
    ColorPalette(Function<Integer, IColorPalette> factory) {
        this.factory = factory;
    }

    /**
     * Creates the color palette corresponding to this constant.
     *
     * @param maxIterations The maximum number of iterations.
     *
     * @return The created color palette.
     */
    public IColorPalette createPalette(int maxIterations) {
        return factory.apply(maxIterations);
    }
}