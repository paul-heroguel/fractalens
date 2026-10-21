package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;
import java.util.function.Function;

/**
 * Enumeration representing predefined color palettes for fractals.
 */
public enum ColorPalette {
    GRAYSCALE(maxIter -> new GrayscaleColorPalette()), //niveaux de gris classique
    INVERTED_GRAYSCALE(maxIter -> new InvertedColorPaletteDecorator(new GrayscaleColorPalette())), //niveaux de gris inversés
    FIRE_GRADIENT(maxIter -> new GradientColorPalette(Color.RED, Color.YELLOW)), //dégradé rouge à Jaune
    OCEAN_GRADIENT(maxIter -> new GradientColorPalette(new Color(0, 0, 128), Color.CYAN)), //dégradé bleu foncé à Cyan
    NEON_GRADIENT(maxIter -> new GradientColorPalette(new Color(75, 0, 130), Color.MAGENTA)), //dégradé violet à Rose Magenta
    RED_MASK(maxIter -> new MaskColorPalette(new GradientColorPalette(Color.BLACK, Color.WHITE), true, false, false)), //masque canal rouge sur dégradé
    GREEN_MASK(maxIter -> new MaskColorPalette(new GradientColorPalette(Color.BLACK, Color.WHITE), false, true, false)), //masque canal vert sur dégradé
    BLUE_MASK(maxIter -> new MaskColorPalette(new GradientColorPalette(Color.BLACK, Color.WHITE), false, false, true)), //masque canal bleu sur dégradé
    FIXED_PALETTE(maxIter -> new FixedColorPalette()), //palette à couleurs fixes
    INVERTED_NATURE(maxIter -> new InvertedColorPaletteDecorator(
            new GradientColorPalette(Color.GREEN, Color.YELLOW)
    ));//dégradé Vert/Jaune inversé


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