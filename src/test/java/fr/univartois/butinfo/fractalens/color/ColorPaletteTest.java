package fr.univartois.butinfo.fractalens.color;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class ColorPaletteTest {

    @ParameterizedTest //tourne plusieurs fois dans l'enum
    @EnumSource(ColorPalette.class) //verification des 10 palettes
    void testAllPalettesCreation(ColorPalette paletteEnum) {
        IColorPalette palette = paletteEnum.createPalette(100); //fabrique de la palette
        assertNotNull(palette, "La palette ne doit pas être nulle : " + paletteEnum.name());
        //la palette ne doit pas etre nulle
    }

    @Test
    void testCreateGrayscalePalette() {
        IColorPalette palette = ColorPalette.GRAYSCALE.createPalette(100);
        //utilisation methode createPalette sur grayscale
        assertNotNull(palette); //l'instance ne doit pas etre nulle
    }

    @Test
    void testCreateInvertedGrayscalePalette() {
        IColorPalette palette = ColorPalette.INVERTED_GRAYSCALE.createPalette(100);
        assertNotNull(palette);
    }
}