package fr.univartois.butinfo.fractalens.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.sequence.JuliaSequence;

/**
 * The RotationAnimationGeneratorFactoryTest class tests the {@link RotationAnimationGeneratorFactory} class.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
class RotationAnimationGeneratorFactoryTest {

    private FractalGeneratorBuilder builder;

    @BeforeEach
    void setUp() {
        builder = new FractalGeneratorBuilder()
                .setSize(20, 20)
                .setMaxIterations(50)
                .setZoom(0.1)
                .setPalette((n, max) -> new Color(n, n, n));
    }

    @Test
    void testNumberOfImages() {
        AnimatedFractalGenerator animation = RotationAnimationGeneratorFactory
                .createRotationAnimation(builder, new Complex(-0.4, 0.6), 0.1, 10);

        assertEquals(10, animation.getGenerators().size());
    }

    @Test
    void testNoRotationGivesSameImages() {
        AnimatedFractalGenerator animation = RotationAnimationGeneratorFactory
                .createRotationAnimation(builder, new Complex(-0.4, 0.6), 0, 3);

        IFractalGenerator first = animation.getGenerators().get(0);
        IFractalGenerator last = animation.getGenerators().get(2);

        assertEquals(first.computePixelColor(10, 13), last.computePixelColor(10, 13));
    }

    @Test
    void testHalfTurn() {
        // a half turn transforms c = 0.5 into c = -0.5
        AnimatedFractalGenerator animation = RotationAnimationGeneratorFactory
                .createRotationAnimation(builder, new Complex(0.5, 0), Math.PI, 2);

        FractalGenerator expected = builder
                .setSequence((z0, nbTerms) -> new JuliaSequence(z0, new Complex(-0.5, 0), nbTerms))
                .build();

        IFractalGenerator second = animation.getGenerators().get(1);

        assertEquals(expected.computePixelColor(10, 10), second.computePixelColor(10, 10));
    }
}
