package fr.univartois.butinfo.fractalens.generator;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import fr.univartois.butinfo.fractalens.image.IFractalImage;

/**
 * Composite implementation of IFractalGenerator to handle multiple sequential fractal frames.
 */
public class AnimatedFractalGenerator implements IFractalGenerator {

    private final List<IFractalGenerator> generators = new ArrayList<>();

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

    @Override
    public IFractalImage generateImage() { //parcourt liste des gene
        IFractalImage lastImage = null;
        for (IFractalGenerator generator : generators) {
            lastImage = generator.generateImage(); // appelle la methode sur chacun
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
    public void saveImage() { // sauvegarde l'image de la séquence
        for (IFractalGenerator generator : generators) {
            generator.saveImage();
        }
    }
}