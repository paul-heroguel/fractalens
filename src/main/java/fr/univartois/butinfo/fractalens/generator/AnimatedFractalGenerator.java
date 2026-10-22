package fr.univartois.butinfo.fractalens.generator;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import com.madgag.gif.fmsware.AnimatedGifEncoder;

import fr.univartois.butinfo.fractalens.image.IFractalImage;

/**
 * Composite implementation of IFractalGenerator to handle multiple sequential fractal frames
 * and export them as an animated GIF.
 */
public class AnimatedFractalGenerator implements IFractalGenerator {

    private final List<IFractalGenerator> generators = new ArrayList<>();
    private String outputPath = "fractal.gif";
    private int delayMs = 100; // Délai par défaut entre deux images (ex: 100 ms = 10 fps)

    /**
     * Adds a generator frame to this composite.
     *
     * @param generator The generator to add.
     */
    public void addGenerator(IFractalGenerator generator) {
        this.generators.add(generator);
    }

    /**
     * Gets all children generators stored in the composite.
     *
     * @return List of IFractalGenerator instances.
     */
    public List<IFractalGenerator> getGenerators() {
        return generators;
    }

    public void setOutputPath(String outputPath) {
        this.outputPath = outputPath;
    }

    public void setDelayMs(int delayMs) {
        this.delayMs = delayMs;
    }

    @Override
    public IFractalImage generateImage() {
        IFractalImage lastImage = null;
        for (IFractalGenerator generator : generators) {
            lastImage = generator.generateImage();
        }
        return lastImage;
    }

    @Override
    public Color computePixelColor(int row, int column) {
        if (generators.isEmpty()) {
            return Color.BLACK;
        }
        return generators.get(0).computePixelColor(row, column);
    }

    @Override
    public void saveImage() {
        if (generators.isEmpty()) {
            return;
        }

        AnimatedGifEncoder encoder = new AnimatedGifEncoder();
        encoder.start(outputPath);
        encoder.setDelay(delayMs);
        encoder.setRepeat(0); // 0 = boucle infinie
        encoder.setQuality(10);

        for (IFractalGenerator generator : generators) {
            // Génère l'image pour chaque frame
            IFractalImage fractalImage = generator.generateImage();

            // Convertit l'IFractalImage en BufferedImage
            BufferedImage bufferedImage = fractalImage.asBufferedImage();

            // Ajoute la frame au GIF
            encoder.addFrame(bufferedImage);
        }

        encoder.finish();
    }
}