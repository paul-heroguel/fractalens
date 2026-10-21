package fr.univartois.butinfo.fractalens.color;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class ColorPaletteTest {

    @Test
    void testCreateGrayscalePalette() {
        IColorPalette palette = ColorPalette.GRAYSCALE.createPalette(100);
        assertNotNull(palette);
    }

    @Test
    void testCreateInvertedGrayscalePalette() {
        IColorPalette palette = ColorPalette.INVERTED_GRAYSCALE.createPalette(100);
        assertNotNull(palette);
    }
}