package fr.univartois.butinfo.fractalens.color;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;
import org.junit.jupiter.api.Test;

/**
 * Test class for {@link MaskColorPalette}.
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
class MaskColorPaletteTest {

    private static final IColorPalette MOCK_PALETTE = (iterations, max) -> new Color(100, 150, 200);

    @Test
    void testKeepOnlyRed() {
        IColorPalette redOnly = new MaskColorPalette(MOCK_PALETTE, true, false, false);
        Color color = redOnly.getColor(10, 100);

        assertEquals(100, color.getRed());
        assertEquals(0, color.getGreen());
        assertEquals(0, color.getBlue());
    }

    @Test
    void testKeepGreenAndBlue() {
        IColorPalette cyanOnly = new MaskColorPalette(MOCK_PALETTE, false, true, true);
        Color color = cyanOnly.getColor(10, 100);

        assertEquals(0, color.getRed());
        assertEquals(150, color.getGreen());
        assertEquals(200, color.getBlue());
    }
}