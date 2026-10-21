package fr.univartois.butinfo.fractalens.generator;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.function.BiFunction;

import fr.univartois.butinfo.fractalens.color.IColorPalette;
import fr.univartois.butinfo.fractalens.complex.IComplex;
import fr.univartois.butinfo.fractalens.complex.IComplexPlane;
import fr.univartois.butinfo.fractalens.complex.sequence.IComplexSequence;
import fr.univartois.butinfo.fractalens.image.BufferedImageAdapter;
import fr.univartois.butinfo.fractalens.image.IFractalImage;

/**
 * Generates a fractal image by evaluating a complex sequence on each pixel.
 */
public class FractalGenerator implements IFractalGenerator {

    private final int width;
    private final int height;
    private final IComplexPlane plane;

    private final BiFunction<IComplex, Integer, IComplexSequence> sequenceFactory;

    private final int maxIterations;
    private final IColorPalette palette;
    private final String outputPath;

    private IFractalImage image;

    /**
     * Creates a generator using its builder.
     *
     * @param builder the builder containing the configuration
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
     * Generates a full fractal image.
     *
     * @return the generated image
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
     * Computes the color of a given pixel.
     *
     * @param row the row of the pixel
     * @param column the column of the pixel
     * @return the computed color
     */
    @Override
    public Color computePixelColor(int row, int column) {
        IComplex first = plane.asComplex(row, column);
        IComplexSequence sequence = sequenceFactory.apply(first, maxIterations);

        int nbIterations = 0;

        for (IComplex term : sequence) {
            nbIterations++;
        }

        return palette.getColor(nbIterations, maxIterations);
    }

    /**
     * Saves the generated image.
     */
    @Override
    public void saveImage() {
        if (image == null) {
            throw new IllegalStateException(
                    "Generate the image before saving it.");
        }

        try {
            image.saveAs(outputPath);
        } catch (IOException e) {
            System.err.println("Unable to save the image in " + outputPath);
        }
    }
}