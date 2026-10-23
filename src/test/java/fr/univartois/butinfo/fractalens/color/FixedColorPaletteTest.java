package fr.univartois.butinfo.fractalens.color;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;
import org.junit.jupiter.api.Test;

/**
 * The FixedColorPaletteTest class tests the {@link FixedColorPalette} class.
 *
 * @author Aya Khemmou
 *
 * @version 0.1.0
 */
class FixedColorPaletteTest {

    @Test
    void testGetColor() {
        FixedColorPalette palette = new FixedColorPalette();

        assertEquals(Color.PINK, palette.getColor(1, 100));
        assertEquals(Color.MAGENTA, palette.getColor(2, 100));
        assertEquals(Color.BLACK, palette.getColor(100, 100));
    }
}