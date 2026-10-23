package fr.univartois.butinfo.fractalens.generator;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import fr.univartois.butinfo.fractalens.color.ColorPalette;
import fr.univartois.butinfo.fractalens.color.IColorPalette;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.ComplexPlane;
import fr.univartois.butinfo.fractalens.complex.IComplex;
import fr.univartois.butinfo.fractalens.complex.IComplexPlane;
import fr.univartois.butinfo.fractalens.complex.ScaleComplexPlane;
import fr.univartois.butinfo.fractalens.complex.TranslateComplexPlane;
import fr.univartois.butinfo.fractalens.complex.sequence.ComplexSequenceType;
import fr.univartois.butinfo.fractalens.complex.sequence.IComplexSequence;

/**
 * The FractalGeneratorBuilder class configures a fractal generator step by step (Builder
 * design pattern): sequence, number of iterations, size, zoom, center, color palette and
 * output file.
 *
 * @author Aya Khemmou
 *
 * @version 0.1.0
 */
public class FractalGeneratorBuilder {

    /**
     * The width of the image, measured in pixels.
     */
    private int width = 800;
    /**
     * The height of the image, measured in pixels.
     */
    private int height = 600;
    /**
     * The maximum number of iterations to perform on each sequence.
     */
    private int maxIterations = 100;
    /**
     * The scale applied on the complex plane.
     */
    private double zoom = 0.004;

    /**
     * The center of the image.
     */
    private IComplex center = new Complex(0, 0);

    /**
     * The color palette used to color the pixels.
     */
    private IColorPalette palette;
    /**
     * The predefined color palette chosen, if any (to recreate it when the number
     * of iterations changes).
     */
    private ColorPalette paletteType;

    /**
     * The path of the file in which to save the image.
     */
    private String outputPath = "fractal.png";

    /**
     * The function creating the sequence to evaluate from its first term and the
     * maximum number of terms.
     */
    private BiFunction<IComplex, Integer, IComplexSequence> sequenceFactory;

    /**
     * Creates a new FractalGeneratorBuilder, with the default values.
     */
    public FractalGeneratorBuilder() {
        // nothing to initialize
    }

    /**
     * Sets the size of the image.
     *
     * @param width The width of the image, measured in pixels.
     * @param height The height of the image, measured in pixels.
     *
     * @return This builder.
     */
    public FractalGeneratorBuilder setSize(int width, int height) {
        this.width = width;
        this.height = height;
        return this;
    }

    /**
     * Sets the maximum number of iterations.
     *
     * @param maxIterations The maximum number of iterations.
     *
     * @return This builder.
     */
    public FractalGeneratorBuilder setMaxIterations(int maxIterations) {
        this.maxIterations = maxIterations;

        // the predefined palette is recreated with the new number of iterations
        if (paletteType != null) {
            this.palette = paletteType.createPalette(maxIterations);
        }

        return this;
    }

    /**
     * Sets the scale applied on the complex plane.
     *
     * @param zoom The scale.
     *
     * @return This builder.
     */
    public FractalGeneratorBuilder setZoom(double zoom) {
        this.zoom = zoom;
        return this;
    }

    /**
     * Sets the center of the image.
     *
     * @param center The center of the image.
     *
     * @return This builder.
     */
    public FractalGeneratorBuilder setCenter(IComplex center) {
        this.center = center;
        return this;
    }

    /**
     * Sets the color palette to use.
     *
     * @param palette The color palette.
     *
     * @return This builder.
     *
     * @throws IllegalArgumentException If the palette is {@code null}.
     */
    public FractalGeneratorBuilder setPalette(IColorPalette palette) {
        if (palette == null) {
            throw new IllegalArgumentException(
                    "The palette must not be null.");
        }

        this.palette = palette;
        this.paletteType = null;

        return this;
    }

    /**
     * Sets the color palette to use, from the {@link ColorPalette} enumeration.
     *
     * @param palette The predefined color palette.
     *
     * @return This builder.
     *
     * @throws IllegalArgumentException If the palette is {@code null}.
     */
    public FractalGeneratorBuilder setPalette(ColorPalette palette) {
        if (palette == null) {
            throw new IllegalArgumentException(
                    "The palette type must not be null.");
        }

        this.paletteType = palette;
        this.palette = palette.createPalette(maxIterations);

        return this;
    }

    /**
     * Sets the path of the file in which to save the image.
     *
     * @param outputPath The path of the output file.
     *
     * @return This builder.
     */
    public FractalGeneratorBuilder setOutputPath(String outputPath) {
        this.outputPath = outputPath;
        return this;
    }

    /**
     * Sets the complex sequence to use, from the function creating it.
     *
     * @param sequenceFactory The function creating the sequence from its first term and
     *        the maximum number of terms.
     *
     * @return This builder.
     */
    public FractalGeneratorBuilder setSequence(
            BiFunction<IComplex, Integer, IComplexSequence> sequenceFactory) {

        this.sequenceFactory = sequenceFactory;
        return this;
    }

    /**
     * Sets the complex sequence to use, from the {@link ComplexSequenceType} enumeration.
     *
     * @param type The type of complex sequence.
     *
     * @return This builder.
     *
     * @throws IllegalArgumentException If the type is {@code null}.
     */
    public FractalGeneratorBuilder setSequence(ComplexSequenceType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                    "The sequence type must not be null.");
        }

        this.sequenceFactory = type.getSequenceFactory();

        return this;
    }

    /**
     * Builds the fractal generator, after checking the parameters.
     *
     * @return The configured fractal generator.
     *
     * @throws IllegalStateException If a parameter is missing or invalid.
     */
    public FractalGenerator build() {
        if (width <= 0 || height <= 0) {
            throw new IllegalStateException(
                    "The size of the image must be positive.");
        }

        if (maxIterations <= 0) {
            throw new IllegalStateException(
                    "The maximum number of iterations must be positive.");
        }

        if (!Double.isFinite(zoom) || zoom <= 0) {
            throw new IllegalStateException(
                    "The zoom must be positive and finite.");
        }

        if (center == null) {
            throw new IllegalStateException(
                    "The center must be defined.");
        }

        if (sequenceFactory == null) {
            throw new IllegalStateException(
                    "A complex sequence must be defined.");
        }

        if (palette == null) {
            throw new IllegalStateException(
                    "A color palette must be defined.");
        }

        if (outputPath == null || outputPath.isBlank()) {
            throw new IllegalStateException(
                    "The output path must be defined.");
        }

        return new FractalGenerator(this);
    }

    /**
     * Builds a zoom animation saved as an animated GIF.
     *
     * @param nbFrames The number of images in the animation.
     * @param zoomFactor The factor by which the zoom is multiplied between two images
     *        (between 0 and 1).
     * @param delay The delay between two images (in hundredths of a second).
     * @param loop Whether the animation loops.
     *
     * @return The configured animated GIF generator.
     */
    public AnimatedGifGenerator buildZoomAnimation(
            int nbFrames,
            double zoomFactor,
            int delay,
            boolean loop) {

        List<IFractalGenerator> generators = new ArrayList<>();
        double currentZoom = this.zoom;

        for (int i = 0; i < nbFrames; i++) {
            FractalGenerator frameGenerator = new FractalGeneratorBuilder()
                    .setSize(width, height)
                    .setMaxIterations(maxIterations)
                    .setZoom(currentZoom)
                    .setCenter(center)
                    .setSequence(sequenceFactory)
                    .setPalette(palette)
                    .setOutputPath("frame_" + i + ".png")
                    .build();

            generators.add(frameGenerator);
            currentZoom *= zoomFactor;
        }

        return new AnimatedGifGenerator(generators, outputPath, delay, loop);
    }

    /**
     * Builds a rotation animation of the Julia fractal, using
     * {@link RotationAnimationGeneratorFactory}.
     *
     * @param constant The constant c of the first image.
     * @param angleStep The angle (in radians) added between two images.
     * @param frameCount The number of images in the animation.
     *
     * @return The composite generator containing all the images of the animation.
     */
    public AnimatedFractalGenerator buildRotationAnimation(
            IComplex constant,
            double angleStep,
            int frameCount) {
        return RotationAnimationGeneratorFactory.createRotationAnimation(
                this, constant, angleStep, frameCount);
    }

    /**
     * Gives the width of the image.
     *
     * @return The width of the image, measured in pixels.
     */
    int getWidth() {
        return width;
    }

    /**
     * Gives the height of the image.
     *
     * @return The height of the image, measured in pixels.
     */
    int getHeight() {
        return height;
    }

    /**
     * Gives the maximum number of iterations.
     *
     * @return The maximum number of iterations.
     */
    int getMaxIterations() {
        return maxIterations;
    }

    /**
     * Creates the complex plane of the image, with the zoom and the center.
     *
     * @return The complex plane of the image.
     */
    IComplexPlane getPlane() {
        IComplexPlane plane = new ComplexPlane(width, height);
        // 1. the zoom is applied first
        plane = new ScaleComplexPlane(plane, zoom);
        // 2. then the translation, so that the zoom does not move the center
        return new TranslateComplexPlane(plane, center);
    }

    /**
     * Gives the function creating the sequence to evaluate.
     *
     * @return The function creating the sequence.
     */
    BiFunction<IComplex, Integer, IComplexSequence> getSequenceFactory() {
        return sequenceFactory;
    }

    /**
     * Gives the color palette.
     *
     * @return The color palette.
     */
    IColorPalette getPalette() {
        return palette;
    }

    /**
     * Gives the path of the output file.
     *
     * @return The path of the output file.
     */
    String getOutputPath() {
        return outputPath;
    }
}