package fr.univartois.butinfo.fractalens.generator;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;
import java.io.File;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import fr.univartois.butinfo.fractalens.color.IColorPalette;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;
import fr.univartois.butinfo.fractalens.complex.sequence.JuliaSequence;
import fr.univartois.butinfo.fractalens.image.IFractalImage;

/**
 * The FractalGeneratorTest class tests the {@link FractalGenerator} class.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
class FractalGeneratorTest {

    /**
     * The maximum number of iterations used in the tests.
     */
    private static final int MAX_ITERATIONS = 100;

    /**
     * A palette giving a gray level equal to the number of iterations, so that the tests
     * can check the number of iterations computed by the generator.
     */
    private static final IColorPalette PALETTE = (n, max) -> new Color(n, n, n);

    /**
     * Creates a generator for Julia's sequence with c = 0 on a 10x10 image.
     *
     * @param outputPath The path of the file in which to save the image.
     *
     * @return The created generator.
     */
    private static FractalGenerator createGenerator(String outputPath) {
        IComplex c = new Complex(0, 0);

        return new FractalGeneratorBuilder()
                .setSize(10, 10)
                .setMaxIterations(MAX_ITERATIONS)
                .setZoom(1.0)
                .setCenter(new Complex(0, 0))
                .setSequence((z0, nbTerms) ->
                        new JuliaSequence(z0, c, nbTerms))
                .setPalette(PALETTE)
                .setOutputPath(outputPath)
                .build();
    }

    /**
     * Tests that a point which does not diverge gets the color of the maximum number of
     * iterations.
     */
    @Test
    void testComputePixelColorWhenNotDiverging() {
        FractalGenerator generator = createGenerator("unused.png");

        // The pixel (5, 5) is the center of the plane, i.e. z0 = 0, which never diverges.
        Color color = generator.computePixelColor(5, 5);

        assertEquals(new Color(MAX_ITERATIONS, MAX_ITERATIONS, MAX_ITERATIONS), color);
    }

    /**
     * Tests that a point which diverges immediately gets the color of 0 iteration.
     */
    @Test
    void testComputePixelColorWhenDiverging() {
        FractalGenerator generator = createGenerator("unused.png");

        // The pixel (0, 0) is z0 = -5 + 5i, whose modulus is already greater than 2.
        Color color = generator.computePixelColor(0, 0);

        assertEquals(new Color(0, 0, 0), color);
    }

    /**
     * Tests that the generated image has the expected dimensions.
     */
    @Test
    void testGenerateImage() {
        FractalGenerator generator = createGenerator("unused.png");

        IFractalImage image = generator.generateImage();

        assertEquals(10, image.getWidth());
        assertEquals(10, image.getHeight());
    }

    /**
     * Tests that the generated image is saved in the output file.
     *
     * @param folder A temporary folder in which to save the image.
     */
    @Test
    void testSaveImage(@TempDir Path folder) {
        File file = folder.resolve("fractal.png").toFile();
        FractalGenerator generator = createGenerator(file.getPath());

        generator.generateImage();
        generator.saveImage();

        assertTrue(file.exists());
    }

    /**
     * Tests that saving the image in a folder which does not exist does not stop the
     * program: the error is only written in the log.
     *
     * @param folder A temporary folder in which the missing folder is searched.
     */
    @Test
    void testSaveImageInMissingFolder(@TempDir Path folder) {
        File file = folder.resolve("missing").resolve("fractal.png").toFile();
        FractalGenerator generator = createGenerator(file.getPath());

        generator.generateImage();

        assertDoesNotThrow(generator::saveImage);
        assertFalse(file.exists());
    }
}
