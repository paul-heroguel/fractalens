package fr.univartois.butinfo.fractalens.generator;

/**
 * Fabrique permettant de créer une animation de zoom sur une fractale.
 */
public class ZoomAnimationGeneratorFactory {

    private ZoomAnimationGeneratorFactory() {
        // Constructeur privé
    }

    /**
     * Surcharge à 3 arguments utilisant 5 images par défaut (attendu par le test).
     */
    public static AnimatedFractalGenerator createZoomAnimation(
            FractalGeneratorBuilder baseBuilder,
            double initialScale,
            double zoomFactor) {
        return createZoomAnimation(baseBuilder, initialScale, zoomFactor, 5);
    }

    /**
     * Méthode principale avec nombre d'images personnalisable.
     */
    public static AnimatedFractalGenerator createZoomAnimation(
            FractalGeneratorBuilder baseBuilder,
            double initialScale,
            double zoomFactor,
            int frameCount) {

        AnimatedFractalGenerator composite = new AnimatedFractalGenerator();
        double currentScale = initialScale;

        for (int i = 0; i < frameCount; i++) {
            baseBuilder.setZoom(currentScale);
            composite.addGenerator(baseBuilder.build());
            currentScale *= zoomFactor;
        }

        return composite;
    }
}