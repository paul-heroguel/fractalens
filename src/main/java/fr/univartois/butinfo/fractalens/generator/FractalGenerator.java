/*
 * FractaLens - A Fractal Generator Library Developed in Lens.
 * Copyright (c) 2022-2026 Romain Wallon - Université d'Artois.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to
 * deal in the Software without restriction, including without limitation the
 * rights to use, copy, modify, merge, publish, distribute, sublicense, and/or
 * sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
 * IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR
 * OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE
 * USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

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
 * The FractalGenerator class generates a fractal image by evaluating a complex sequence
 * on each pixel of the image, and by choosing the color of this pixel based on the number
 * of iterations performed before the sequence diverges.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
public class FractalGenerator implements IFractalGenerator {

    /**
     * The width of the image to generate, measured in pixels.
     */
    private final int width;

    /**
     * The height of the image to generate, measured in pixels.
     */
    private final int height;

    /**
     * The complex plane associating a complex number to each pixel of the image.
     */
    private final IComplexPlane plane;

    /**
     * The function creating the sequence to evaluate from its first term and the
     * maximum number of terms to compute.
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
     * The path of the file in which to save the generated image.
     */
    private final String outputPath;

    /**
     * The last generated image.
     */
    private IFractalImage image;

    /**
     * Creates a new FractalGenerator.
     *
     * @param width The width of the image to generate, measured in pixels.
     * @param height The height of the image to generate, measured in pixels.
     * @param plane The complex plane associating a complex number to each pixel.
     * @param sequenceFactory The function creating the sequence to evaluate from its first
     *        term and the maximum number of terms to compute.
     * @param maxIterations The maximum number of iterations to perform on each sequence.
     * @param palette The color palette used to choose the color of each pixel.
     * @param outputPath The path of the file in which to save the generated image.
     */
    public FractalGenerator(int width, int height, IComplexPlane plane,
            BiFunction<IComplex, Integer, IComplexSequence> sequenceFactory,
            int maxIterations, IColorPalette palette, String outputPath) {
        this.width = width;
        this.height = height;
        this.plane = plane;
        this.sequenceFactory = sequenceFactory;
        this.maxIterations = maxIterations;
        this.palette = palette;
        this.outputPath = outputPath;
    }

    /**
     * Generates a full fractal image.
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
     * Computes the color of a given pixel.
     * This method iterates of the sequence considered by this generator to evaluate the
     * number of iterations required to decide whether this sequence diverges.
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
        for (IComplex term : sequence) {
            nbIterations++;
        }

        return palette.getColor(nbIterations, maxIterations);
    }

    /**
     * Saves the generated image in the output file.
     */
    @Override
    public void saveImage() {
        try {
            image.saveAs(outputPath);
        } catch (IOException e) {
            System.err.println("Unable to save the image in " + outputPath);
        }
    }

}
