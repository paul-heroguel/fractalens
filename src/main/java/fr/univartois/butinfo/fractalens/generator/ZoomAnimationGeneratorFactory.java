package fr.univartois.butinfo.fractalens.generator;

/**
 * The ZoomAnimationGeneratorFactory class creates zoom animations on a fractal: between
 * two successive images, the scale is multiplied by a zoom factor.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
public class ZoomAnimationGeneratorFactory {

    /**
     * Disables instantiation of this utility class.
     */
    private ZoomAnimationGeneratorFactory() {
        // utility class
    }

    /**
     * Creates a zoom animation with 5 images.
     *
     * @param baseBuilder The builder configuring the common properties of the images.
     * @param initialScale The scale of the first image.
     * @param zoomFactor The factor by which the scale is multiplied between two images
     *        (between 0 and 1 to zoom in).
     *
     * @return The composite generator containing all the images of the animation.
     */
    public static AnimatedFractalGenerator createZoomAnimation(
            FractalGeneratorBuilder baseBuilder,
            double initialScale,
            double zoomFactor) {
        return createZoomAnimation(baseBuilder, initialScale, zoomFactor, 5);
    }

    /**
     * Creates a zoom animation.
     *
     * @param baseBuilder The builder configuring the common properties of the images.
     * @param initialScale The scale of the first image.
     * @param zoomFactor The factor by which the scale is multiplied between two images
     *        (between 0 and 1 to zoom in).
     * @param frameCount The number of images in the animation.
     *
     * @return The composite generator containing all the images of the animation.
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