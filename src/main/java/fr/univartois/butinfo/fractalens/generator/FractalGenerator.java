package fr.univartois.butinfo.fractalens.generator;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.function.BiFunction;
import java.util.logging.Logger;

import fr.univartois.butinfo.fractalens.color.IColorPalette;
import fr.univartois.butinfo.fractalens.complex.IComplex;
import fr.univartois.butinfo.fractalens.complex.IComplexPlane;
import fr.univartois.butinfo.fractalens.complex.sequence.IComplexSequence;
import fr.univartois.butinfo.fractalens.image.BufferedImageAdapter;
import fr.univartois.butinfo.fractalens.image.IFractalImage;

/**
 * The FractalGenerator class generates a fractal image by evaluating a complex sequence on
 * each pixel, and by choosing the color of the pixel from the number of iterations
 * performed before the sequence diverges.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
public class FractalGenerator implements IFractalGenerator {

    /**
     * The logger used to report the errors when saving the image.
     */
    private static final Logger LOGGER = Logger.getLogger(FractalGenerator.class.getName());

    /**
     * The width of the image, measured in pixels.
     */
    private final int width;
    /**
     * The height of the image, measured in pixels.
     */
    private final int height;
    /**
     * The complex plane associating a complex number to each pixel.
     */
    private final IComplexPlane plane;

    /**
     * The function creating the sequence to evaluate from its first term and the
     * maximum number of terms.
     */
    private final BiFunction<IComplex, Integer, IComplexSequence> sequenceFactory;

    /**
     * The maximum number of iterations to perform on each sequence.
     */
    private final int maxIterations;
    /**
     * The color palette used to choose the color of each pixel.
     */
    private final IColorPalette palette;
    /**
     * The path of the file in which to save the image.
     */
    private final String outputPath;

    /**
     * The last generated image.
     */
    private IFractalImage image;

    /**
     * Creates a new FractalGenerator from its builder.
     *
     * @param builder The builder containing the configuration of the generator.
     */
    public FractalGenerator(FractalGeneratorBuilder builder) {
        this.width = builder.getWidth();
        this.height = builder.getHeight();
        this.plane = builder.getPlane();
        this.sequenceFactory = builder.getSequenceFactory();
        this.maxIterations = builder.getMaxIterations();
        this.palette = builder.getPalette();
        this.outputPath = builder.getOutputPath();
    }

    /**
     * Generates a full fractal image, by computing the color of each pixel.
     *
     * @return The generated image.
     */
    @Override
    public IFractalImage generateImage() {
        image = new BufferedImageAdapter(
                new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB));

        for (int row = 0; row < height; row++) {
            for (int column = 0; column < width; column++) {
                image.setColor(row, column, computePixelColor(row, column));
            }
        }

        return image;
    }

    /**
     * Computes the color of a given pixel, by counting the number of terms of the
     * sequence starting at this pixel before it diverges.
     *
     * @param row The row of the pixel.
     * @param column The column of the pixel.
     *
     * @return The computed color for the pixel.
     */
    @Override
    public Color computePixelColor(int row, int column) {
        IComplex first = plane.asComplex(row, column);
        IComplexSequence sequence = sequenceFactory.apply(first, maxIterations);

        int nbIterations = 0;

        for (IComplex _ : sequence) {
            nbIterations++;
        }

        return palette.getColor(nbIterations, maxIterations);
    }

    /**
     * Saves the generated image in the output file.
     *
     * @throws IllegalStateException If the image has not been generated yet.
     */
    @Override
    public void saveImage() {
        if (image == null) {
            throw new IllegalStateException(
                    "Generate the image before saving it.");
        }

        try {
            image.saveAs(outputPath);
        } catch (IOException _) {
            LOGGER.warning(() -> "Unable to save the image in " + outputPath);
        }
    }
}