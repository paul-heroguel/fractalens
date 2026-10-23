package fr.univartois.butinfo.fractalens.generator;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import com.madgag.gif.fmsware.AnimatedGifEncoder;

import fr.univartois.butinfo.fractalens.image.IFractalImage;

/**
 * The AnimatedFractalGenerator class is a composite of fractal generators: each generator
 * gives one image of an animation, and all the images are saved together in an animated
 * GIF.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
public class AnimatedFractalGenerator implements IFractalGenerator {

    /**
     * The generators giving the images of the animation.
     */
    private final List<IFractalGenerator> generators = new ArrayList<>();
    /**
     * The path of the GIF file in which to save the animation.
     */
    private String outputPath = "fractal.gif";
    /**
     * The delay between two images, in milliseconds (100 ms = 10 images per second).
     */
    private int delayMs = 100;

    /**
     * Creates a new AnimatedFractalGenerator, without any generator.
     */
    public AnimatedFractalGenerator() {
        // nothing to initialize
    }

    /**
     * Adds a generator, giving one more image to the animation.
     *
     * @param generator The generator to add.
     */
    public void addGenerator(IFractalGenerator generator) {
        this.generators.add(generator);
    }

    /**
     * Gives the generators of this animation.
     *
     * @return The list of the generators.
     */
    public List<IFractalGenerator> getGenerators() {
        return generators;
    }

    /**
     * Sets the path of the GIF file in which to save the animation.
     *
     * @param outputPath The path of the GIF file.
     */
    public void setOutputPath(String outputPath) {
        this.outputPath = outputPath;
    }

    /**
     * Sets the delay between two images.
     *
     * @param delayMs The delay between two images, in milliseconds.
     */
    public void setDelayMs(int delayMs) {
        this.delayMs = delayMs;
    }

    /**
     * Generates the images of all the generators.
     *
     * @return The last generated image, or {@code null} if there is no generator.
     */
    @Override
    public IFractalImage generateImage() {
        IFractalImage lastImage = null;
        for (IFractalGenerator generator : generators) {
            lastImage = generator.generateImage();
        }
        return lastImage;
    }

    /**
     * Computes the color of a pixel in the first image of the animation.
     *
     * @param row The row of the pixel.
     * @param column The column of the pixel.
     *
     * @return The color of the pixel.
     */
    @Override
    public Color computePixelColor(int row, int column) {
        if (generators.isEmpty()) {
            return Color.BLACK;
        }
        return generators.get(0).computePixelColor(row, column);
    }

    /**
     * Generates all the images and saves them in an animated GIF file.
     */
    @Override
    public void saveImage() {
        if (generators.isEmpty()) {
            return;
        }

        AnimatedGifEncoder encoder = new AnimatedGifEncoder();
        encoder.start(outputPath);
        encoder.setDelay(delayMs);
        encoder.setRepeat(0); // 0 = infinite loop
        encoder.setQuality(10);

        for (IFractalGenerator generator : generators) {
            // generates the image of this frame
            IFractalImage fractalImage = generator.generateImage();

            // converts the image into a BufferedImage
            BufferedImage bufferedImage = fractalImage.asBufferedImage();

            // adds the frame to the GIF
            encoder.addFrame(bufferedImage);
        }

        encoder.finish();
    }
}