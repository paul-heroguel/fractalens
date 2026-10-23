package fr.univartois.butinfo.fractalens.image;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;
import java.awt.image.BufferedImage;

import org.junit.jupiter.api.Test;

/**
 * The BufferedImageAdapterTest class tests the {@link BufferedImageAdapter} class.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
class BufferedImageAdapterTest {

    @Test
    void testDimensions() {
        BufferedImage img = new BufferedImage(800, 600, BufferedImage.TYPE_INT_RGB);
        IFractalImage adapter = new BufferedImageAdapter(img);

        assertEquals(600, adapter.getHeight());
        assertEquals(800, adapter.getWidth());
    }

    @Test
    void testSetColor() {
        BufferedImage img = new BufferedImage(800, 600, BufferedImage.TYPE_INT_RGB);
        IFractalImage adapter = new BufferedImageAdapter(img);

        Color red = Color.RED;
        adapter.setColor(10, 20, red);

        assertEquals(red.getRGB(), img.getRGB(20, 10));
    }
}