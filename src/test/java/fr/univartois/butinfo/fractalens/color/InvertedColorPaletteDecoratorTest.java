package fr.univartois.butinfo.fractalens.color;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;

import org.junit.jupiter.api.Test;

/**
 * The InvertedColorPaletteDecoratorTest class tests the {@link InvertedColorPaletteDecorator} class.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
class InvertedColorPaletteDecoratorTest {

    @Test
    void testInvertBlackToWhite() {
        // Palette fictive/stub renvoyant du noir
        IColorPalette blackPalette = (iterations, max) -> Color.BLACK;
        IColorPalette inverted = new InvertedColorPaletteDecorator(blackPalette);

        Color result = inverted.getColor(10, 100);
        assertEquals(Color.WHITE.getRGB(), result.getRGB());
    }

    @Test
    void testInvertCustomColor() {
        // Palette renvoyant du rouge (255, 0, 0) -> attendu : cyan (0, 255, 255)
        IColorPalette redPalette = (iterations, max) -> new Color(255, 0, 0);
        IColorPalette inverted = new InvertedColorPaletteDecorator(redPalette);

        Color result = inverted.getColor(5, 50);
        assertEquals(0, result.getRed());
        assertEquals(255, result.getGreen());
        assertEquals(255, result.getBlue());
    }
}