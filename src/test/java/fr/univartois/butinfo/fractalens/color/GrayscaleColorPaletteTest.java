package fr.univartois.butinfo.fractalens.color;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;

import org.junit.jupiter.api.Test;

/**
 * The GrayscaleColorPaletteTest class tests the {@link GrayscaleColorPalette} class.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
class GrayscaleColorPaletteTest {

    @Test
    void testGetColorBlackWhenMaxReached() {
        IColorPalette palette = new GrayscaleColorPalette();
        assertEquals(Color.BLACK, palette.getColor(100, 100));
    }

    @Test
    void testGetColorGrayscaleRatio() {
        IColorPalette palette = new GrayscaleColorPalette();
        Color halfGray = palette.getColor(50, 100);

        assertEquals(127, halfGray.getRed(), 1);
        assertEquals(127, halfGray.getGreen(), 1);
        assertEquals(127, halfGray.getBlue(), 1);
    }
}