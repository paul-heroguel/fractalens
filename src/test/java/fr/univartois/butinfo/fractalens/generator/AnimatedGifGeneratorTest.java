package fr.univartois.butinfo.fractalens.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.nio.file.Path;
import java.util.List;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import fr.univartois.butinfo.fractalens.image.BufferedImageAdapter;
import fr.univartois.butinfo.fractalens.image.IFractalImage;

/**
 * Tests for AnimatedGifGenerator.
 */
class AnimatedGifGeneratorTest {

    @Test
    void testRejectsEmptyGeneratorList() {
        List<IFractalGenerator> generators = List.of();

        assertThrows(
                IllegalArgumentException.class,
                () -> new AnimatedGifGenerator(
                        generators,
                        "animation.gif",
                        10,
                        true));
    }

    @Test
    void testRejectsNullGeneratorList() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new AnimatedGifGenerator(
                        null,
                        "animation.gif",
                        10,
                        true));
    }

    @Test
    void testRejectsNullGenerator() {
        List<IFractalGenerator> generators =
                java.util.Arrays.asList((IFractalGenerator) null);

        assertThrows(
                IllegalArgumentException.class,
                () -> new AnimatedGifGenerator(
                        generators,
                        "animation.gif",
                        10,
                        true));
    }

    @Test
    void testRejectsNegativeDelay() {
        List<IFractalGenerator> generators = List.of(new FakeGenerator(Color.RED));

        assertThrows(
                IllegalArgumentException.class,
                () -> new AnimatedGifGenerator(
                        generators,
                        "animation.gif",
                        -1,
                        true));
    }

    @Test
    void testRejectsEmptyOutputPath() {
        List<IFractalGenerator> generators = List.of(new FakeGenerator(Color.RED));

        assertThrows(
                IllegalArgumentException.class,
                () -> new AnimatedGifGenerator(
                        generators,
                        " ",
                        10,
                        true));
    }

    @Test
    void testGenerateImageReturnsFirstFrame() {
        AnimatedGifGenerator generator = new AnimatedGifGenerator(
                List.of(
                        new FakeGenerator(Color.RED),
                        new FakeGenerator(Color.BLUE)),
                "animation.gif",
                10,
                true);

        IFractalImage image = generator.generateImage();

        assertEquals(2, image.getWidth());
        assertEquals(2, image.getHeight());
    }

    @Test
    void testSaveImageCreatesAnimatedGif(@TempDir Path folder)
            throws Exception {

        Path output = folder.resolve("animation.gif");

        AnimatedGifGenerator generator = new AnimatedGifGenerator(
                List.of(
                        new FakeGenerator(Color.RED),
                        new FakeGenerator(Color.BLUE)),
                output.toString(),
                10,
                true);

        generator.saveImage();

        assertTrue(output.toFile().exists());
        assertTrue(output.toFile().length() > 0);

        try (ImageInputStream input =
                     ImageIO.createImageInputStream(output.toFile())) {

            var readers = ImageIO.getImageReadersBySuffix("gif");
            assertTrue(readers.hasNext());

            ImageReader reader = readers.next();

            try {
                reader.setInput(input);

                assertEquals(2, reader.getNumImages(true));

                BufferedImage firstFrame = reader.read(0);
                BufferedImage secondFrame = reader.read(1);

                assertEquals(
                        Color.RED.getRGB(),
                        firstFrame.getRGB(0, 0));

                assertEquals(
                        Color.BLUE.getRGB(),
                        secondFrame.getRGB(0, 0));
            } finally {
                reader.dispose();
            }
        }
    }

    /**
     * A simple generator used to create test images.
     */
    private static class FakeGenerator implements IFractalGenerator {

        private final Color color;

        FakeGenerator(Color color) {
            this.color = color;
        }

        @Override
        public IFractalImage generateImage() {
            BufferedImage image = new BufferedImage(
                    2,
                    2,
                    BufferedImage.TYPE_INT_RGB);

            for (int row = 0; row < 2; row++) {
                for (int column = 0; column < 2; column++) {
                    image.setRGB(column, row, color.getRGB());
                }
            }

            return new BufferedImageAdapter(image);
        }

        @Override
        public Color computePixelColor(int row, int column) {
            return color;
        }

        @Override
        public void saveImage() {
            // No file is needed for this test generator.
        }
    }
}