package fr.univartois.butinfo.fractalens.color;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;
import org.junit.jupiter.api.Test;

class FixedColorPaletteTest {

    @Test
    void testGetColor() {
        FixedColorPalette palette = new FixedColorPalette();

        assertTrue(palette.getColor(1, 100).equals(Color.PINK));
        assertTrue(palette.getColor(2, 100).equals(Color.MAGENTA));
        assertTrue(palette.getColor(100, 100).equals(Color.BLACK));
    }
}