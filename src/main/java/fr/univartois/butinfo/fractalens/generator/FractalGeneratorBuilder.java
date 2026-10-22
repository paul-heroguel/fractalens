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
 * Builder permettant de configurer un générateur de fractales ou une animation GIF.
 */
public class FractalGeneratorBuilder {

    private int width = 800;
    private int height = 600;
    private int maxIterations = 100;
    private double zoom = 0.004;

    private IComplex center = new Complex(0, 0);

    private IColorPalette palette;
    private ColorPalette paletteType;

    private String outputPath = "fractal.png";

    private BiFunction<IComplex, Integer, IComplexSequence> sequenceFactory;

    /**
     * Définit les dimensions de l'image.
     *
     * @param width largeur de l'image
     * @param height hauteur de l'image
     * @return ce builder
     */
    public FractalGeneratorBuilder setSize(int width, int height) {
        this.width = width;
        this.height = height;
        return this;
    }

    /**
     * Définit le nombre maximal d'itérations.
     *
     * @param maxIterations nombre maximal d'itérations
     * @return ce builder
     */
    public FractalGeneratorBuilder setMaxIterations(int maxIterations) {
        this.maxIterations = maxIterations;

        // La palette sera recréée avec le nouveau nombre d'itérations.
        if (paletteType != null) {
            this.palette = paletteType.createPalette(maxIterations);
        }

        return this;
    }

    /**
     * Définit le zoom.
     *
     * @param zoom niveau de zoom
     * @return ce builder
     */
    public FractalGeneratorBuilder setZoom(double zoom) {
        this.zoom = zoom;
        return this;
    }

    /**
     * Définit le centre du plan complexe.
     *
     * @param center centre du plan complexe
     * @return ce builder
     */
    public FractalGeneratorBuilder setCenter(IComplex center) {
        this.center = center;
        return this;
    }

    /**
     * Définit directement une palette de couleurs.
     *
     * @param palette palette à utiliser
     * @return ce builder
     */
    public FractalGeneratorBuilder setPalette(IColorPalette palette) {
        if (palette == null) {
            throw new IllegalArgumentException(
                    "La palette ne peut pas être null.");
        }

        this.palette = palette;
        this.paletteType = null;

        return this;
    }

    /**
     * Définit une palette à partir de l'énumération ColorPalette.
     *
     * @param palette type de palette
     * @return ce builder
     */
    public FractalGeneratorBuilder setPalette(ColorPalette palette) {
        if (palette == null) {
            throw new IllegalArgumentException(
                    "Le type de palette ne peut pas être null.");
        }

        this.paletteType = palette;
        this.palette = palette.createPalette(maxIterations);

        return this;
    }

    /**
     * Définit le chemin du fichier de sortie.
     *
     * @param outputPath chemin du fichier
     * @return ce builder
     */
    public FractalGeneratorBuilder setOutputPath(String outputPath) {
        this.outputPath = outputPath;
        return this;
    }

    /**
     * Définit la suite complexe à partir d'une fonction de création.
     *
     * @param sequenceFactory fonction créant la suite complexe
     * @return ce builder
     */
    public FractalGeneratorBuilder setSequence(
            BiFunction<IComplex, Integer, IComplexSequence> sequenceFactory) {

        this.sequenceFactory = sequenceFactory;
        return this;
    }

    /**
     * Définit la suite complexe à partir de l'énumération.
     *
     * @param type type de suite complexe
     * @return ce builder
     */
    public FractalGeneratorBuilder setSequence(ComplexSequenceType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                    "Le type de suite ne peut pas être null.");
        }

        this.sequenceFactory = type.getSequenceFactory();

        return this;
    }

    /**
     * Construit le générateur de fractales après validation des paramètres.
     *
     * @return le générateur configuré
     */
    public FractalGenerator build() {
        if (width <= 0 || height <= 0) {
            throw new IllegalStateException(
                    "Les dimensions de l'image doivent être positives.");
        }

        if (maxIterations <= 0) {
            throw new IllegalStateException(
                    "Le nombre maximal d'itérations doit être positif.");
        }

        if (!Double.isFinite(zoom) || zoom <= 0) {
            throw new IllegalStateException(
                    "Le zoom doit être positif et fini.");
        }

        if (center == null) {
            throw new IllegalStateException(
                    "Le centre doit être défini.");
        }

        if (sequenceFactory == null) {
            throw new IllegalStateException(
                    "Une suite complexe doit être définie.");
        }

        if (palette == null) {
            throw new IllegalStateException(
                    "Une palette de couleurs doit être définie.");
        }

        if (outputPath == null || outputPath.isBlank()) {
            throw new IllegalStateException(
                    "Le chemin du fichier de sortie doit être défini.");
        }

        return new FractalGenerator(this);
    }

    /**
     * Construit une animation GIF de zoom sur la fractale.
     *
     * @param nbFrames nombre d'images dans l'animation
     * @param zoomFactor facteur de réduction du zoom (0 < factor < 1)
     * @param delay délai entre chaque image (en centièmes de seconde)
     * @param loop si l'animation doit tourner en boucle
     * @return un AnimatedGifGenerator configuré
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
     * Construit une animation GIF de rotation pour la fractale de Julia
     * en utilisant la fabrique dédiée.
     *
     * @param constant La constante c initiale de Julia.
     * @param angleStep Le pas d'angle (en radians) entre deux images.
     * @param frameCount Le nombre d'images dans l'animation.
     * @return L'AnimatedGifGenerator configuré.
     */
    public AnimatedFractalGenerator buildRotationAnimation(
            IComplex constant,
            double angleStep,
            int frameCount) {
        return RotationAnimationGeneratorFactory.createRotationAnimation(
                this, constant, angleStep, frameCount);
    }

    int getWidth() {
        return width;
    }

    int getHeight() {
        return height;
    }

    int getMaxIterations() {
        return maxIterations;
    }

    IComplexPlane getPlane() {
        IComplexPlane plane = new ComplexPlane(width, height);
        // 1. Appliquer d'abord le zoom
        plane = new ScaleComplexPlane(plane, zoom);
        // 2. Appliquer ensuite la translation
        return new TranslateComplexPlane(plane, center);
    }

    BiFunction<IComplex, Integer, IComplexSequence> getSequenceFactory() {
        return sequenceFactory;
    }

    IColorPalette getPalette() {
        return palette;
    }

    String getOutputPath() {
        return outputPath;
    }
}