package fr.univartois.butinfo.fractalens.color;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;

import org.junit.jupiter.api.Test;

/**
 * The GradientColorPaletteTest class tests the {@link GradientColorPalette} class.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
class GradientColorPaletteTest {

    @Test
    void testGetColorStartColor() {
        IColorPalette palette = new GradientColorPalette(Color.BLACK, Color.WHITE);
        assertEquals(Color.BLACK, palette.getColor(0, 100));
    }

    @Test
    void testGetColorEndColor() {
        IColorPalette palette = new GradientColorPalette(Color.BLACK, Color.WHITE);
        assertEquals(Color.WHITE, palette.getColor(100, 100));
    }

    @Test
    void testGetColorMiddle() {
        IColorPalette palette = new GradientColorPalette(Color.BLACK, new Color(200, 100, 50));
        Color color = palette.getColor(50, 100);

        assertEquals(100, color.getRed());
        assertEquals(50, color.getGreen());
        assertEquals(25, color.getBlue());
    }
}
