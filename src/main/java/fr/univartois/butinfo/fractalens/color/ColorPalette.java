package fr.univartois.butinfo.fractalens.color;

import java.util.function.Function;

/**
 * Enumeration representing predefined color palettes for fractals.
 */
public enum ColorPalette {

    GRAYSCALE(maxIter -> new GrayscaleColorPalette()),
    INVERTED_GRAYSCALE(maxIter -> new InvertedColorPaletteDecorator(new GrayscaleColorPalette()));

    private final Function<Integer, IColorPalette> factory;

    /**
     * Constructs a ColorPalette enum entry.
     *
     * @param factory The function that creates an IColorPalette instance given maxIterations.
     */
    ColorPalette(Function<Integer, IColorPalette> factory) {
        this.factory = factory;
    }

    /**
     * Creates an instance of the corresponding color palette.
     *
     * @param maxIterations Maximum iterations parameter for the palette.
     * @return The instantiated IColorPalette.
     */
    public IColorPalette createPalette(int maxIterations) {
        return factory.apply(maxIterations);
    }
}