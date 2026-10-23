package fr.univartois.butinfo.fractalens.generator;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;
import fr.univartois.butinfo.fractalens.complex.sequence.JuliaSequence;

/**
 * The RotationAnimationGeneratorFactory class creates animations of Julia fractals, in
 * which the constant c of the sequence rotates between two successive images.
 * Between two images, c is multiplied by the complex number cos(θ) + i sin(θ).
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
public final class RotationAnimationGeneratorFactory {

    /**
     * Disables instantiation of this utility class.
     */
    private RotationAnimationGeneratorFactory() {
        // utility class
    }

    /**
     * Creates an animation of a Julia fractal in which the constant c rotates.
     *
     * @param baseBuilder The builder configuring the common properties of the images.
     * @param constant The constant c used for the first image.
     * @param angleStep The angle (in radians) added between two successive images.
     * @param frameCount The number of images in the animation.
     *
     * @return The composite generator containing all the images of the animation.
     */
    public static AnimatedFractalGenerator createRotationAnimation(
            FractalGeneratorBuilder baseBuilder,
            IComplex constant,
            double angleStep,
            int frameCount) {

        AnimatedFractalGenerator composite = new AnimatedFractalGenerator();

        for (int i = 0; i < frameCount; i++) {
            // rotation of angle θ = i * angleStep: c * (cos(θ) + i sin(θ))
            double angle = i * angleStep;
            IComplex rotation = new Complex(Math.cos(angle), Math.sin(angle));
            IComplex rotatedConstant = constant.multiply(rotation);

            baseBuilder.setSequence(
                    (z0, nbTerms) -> new JuliaSequence(z0, rotatedConstant, nbTerms));
            composite.addGenerator(baseBuilder.build());
        }

        return composite;
    }
}