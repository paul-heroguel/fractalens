package fr.univartois.butinfo.fractalens.color;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;

import org.junit.jupiter.api.Test;

/**
 * The CosineColorPaletteTest class tests the {@link CosineColorPalette} class.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
class CosineColorPaletteTest {

    /**
     * Tests that a point which does not diverge is drawn in black.
     */
    @Test
    void testMaxIterationsIsBlack() {
        CosineColorPalette palette = new CosineColorPalette(40, 0.10, 0.20);

        assertEquals(Color.BLACK, palette.getColor(100, 100));
    }

    /**
     * Tests the color without shift: cos(0) = 1 so the color is white.
     */
    @Test
    void testColorAtZero() {
        CosineColorPalette palette = new CosineColorPalette(40, 0, 0);

        assertEquals(new Color(255, 255, 255), palette.getColor(0, 100));
    }

    /**
     * Tests the color after half of the period: cos(PI) = -1 so the color is black.
     */
    @Test
    void testColorAtHalfPeriod() {
        CosineColorPalette palette = new CosineColorPalette(40, 0, 0);

        assertEquals(new Color(0, 0, 0), palette.getColor(20, 100));
    }

    /**
     * Tests that the colors repeat after a full period.
     */
    @Test
    void testColorsRepeat() {
        CosineColorPalette palette = new CosineColorPalette(40, 0.10, 0.20);

        assertEquals(palette.getColor(5, 100), palette.getColor(45, 100));
    }

}
