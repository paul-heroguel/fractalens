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
 * @version 0.1.0
 */
public final class RotationAnimationGeneratorFactory {

    private RotationAnimationGeneratorFactory() {
        // Constructeur privé
    }

    public static AnimatedFractalGenerator createRotationAnimation(
            FractalGeneratorBuilder baseBuilder,
            IComplex constant,
            double angleStep,
            int frameCount) {

        AnimatedFractalGenerator composite = new AnimatedFractalGenerator();

        for (int i = 0; i < frameCount; i++) {
            // Rotation d'angle θ = i * angleStep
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