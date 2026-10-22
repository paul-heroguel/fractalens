package fr.univartois.butinfo.fractalens.generator;

/**
 * Factory class to build a composite generator with progressive zoom levels.
 */
public class ZoomAnimationGeneratorFactory {

    private ZoomAnimationGeneratorFactory() {
        // Utility class
    }

    /**
     * Creates an AnimatedFractalGenerator configured with a progressive zoom.
     *
     * @param baseBuilder The base builder instance initialized with general properties.
     * @param initialScale The starting scale factor.
     * @param zoomFactor The multiplier applied at each step (e.g., 0.9).
     * @param frameCount The number of frames to produce.
     * @return An AnimatedFractalGenerator populated with zoomed frames.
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