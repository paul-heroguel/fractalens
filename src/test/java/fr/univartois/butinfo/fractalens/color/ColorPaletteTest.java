package fr.univartois.butinfo.fractalens.color;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

/**
 * The ColorPaletteTest class tests the {@link ColorPalette} class.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
class ColorPaletteTest {

    @ParameterizedTest // runs once for each constant of the enumeration
    @EnumSource(ColorPalette.class) // checks all the palettes
    void testAllPalettesCreation(ColorPalette paletteEnum) {
        IColorPalette palette = paletteEnum.createPalette(100); // creates the palette
        assertNotNull(palette, "The palette must not be null: " + paletteEnum.name());
    }

    @Test
    void testCreateGrayscalePalette() {
        IColorPalette palette = ColorPalette.GRAYSCALE.createPalette(100);
        // uses createPalette on GRAYSCALE
        assertNotNull(palette); // the palette must not be null
    }

    @Test
    void testCreateInvertedGrayscalePalette() {
        IColorPalette palette = ColorPalette.INVERTED_GRAYSCALE.createPalette(100);
        assertNotNull(palette);
    }
}