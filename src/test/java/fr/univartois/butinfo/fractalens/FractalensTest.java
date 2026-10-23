package fr.univartois.butinfo.fractalens;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The FractalensTest class tests the command line of the {@link Fractalens} class.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
class FractalensTest {

    /**
     * The temporary folder in which the images are saved.
     */
    @TempDir
    Path folder;

    /**
     * Tests that a single image is generated from the command line.
     */
    @Test
    void testSingleImage() {
        File file = folder.resolve("julia.png").toFile();

        int code = Fractalens.createCommandLine().execute(
                "-f", "JULIA", "-w", "20", "-h", "20", "-n", "10", "-o", file.getPath());

        assertEquals(0, code);
        assertTrue(file.exists());
    }

    /**
     * Tests that the names of the enumerations can be written in lower case.
     */
    @Test
    void testLowerCaseNames() {
        File file = folder.resolve("mandelbrot.png").toFile();

        int code = Fractalens.createCommandLine().execute(
                "-f", "mandelbrot", "-p", "ocean_gradient", "-w", "20", "-h", "20",
                "-x", "-0.75", "-y", "0", "-s", "0.1", "-o", file.getPath());

        assertEquals(0, code);
        assertTrue(file.exists());
    }

    /**
     * Tests that a zoom animation is generated from the command line.
     */
    @Test
    void testZoomAnimation() {
        File file = folder.resolve("zoom.gif").toFile();

        int code = Fractalens.createCommandLine().execute(
                "-f", "MANDELBROT", "-t", "ZOOM", "-i", "3", "-w", "20", "-h", "20",
                "-n", "10", "-o", file.getPath());

        assertEquals(0, code);
        assertTrue(file.exists());
    }

    /**
     * Tests that a rotation animation is generated from the command line.
     */
    @Test
    void testRotationAnimation() {
        File file = folder.resolve("rotation.gif").toFile();

        int code = Fractalens.createCommandLine().execute(
                "--type", "ROTATION", "--image-count", "3", "--width", "20",
                "--height", "20", "--nb-iterations", "10", "--output", file.getPath());

        assertEquals(0, code);
        assertTrue(file.exists());
    }

    /**
     * Tests that a wrong value gives an error code.
     */
    @Test
    void testWrongValue() {
        int code = Fractalens.createCommandLine().execute("-w", "abc");

        assertNotEquals(0, code);
    }

    /**
     * Tests that an unknown fractal name gives an error code.
     */
    @Test
    void testUnknownFractal() {
        int code = Fractalens.createCommandLine().execute("-f", "PIZZA");

        assertNotEquals(0, code);
    }

    /**
     * Tests that the help option does not give an error code.
     */
    @Test
    void testHelp() {
        int code = Fractalens.createCommandLine().execute("--help");

        assertEquals(0, code);
    }

}
