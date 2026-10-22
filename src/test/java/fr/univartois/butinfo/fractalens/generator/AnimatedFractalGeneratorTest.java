package fr.univartois.butinfo.fractalens.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.fractalens.color.ColorPalette;
import fr.univartois.butinfo.fractalens.complex.sequence.ComplexSequenceType;

class AnimatedFractalGeneratorTest {

    private FractalGeneratorBuilder builder;

    @BeforeEach
    void setUp() {
        builder = new FractalGeneratorBuilder()
                .setSequence(ComplexSequenceType.MANDELBROT)
                .setPalette(ColorPalette.GRAYSCALE);
    }

    @Test
    void testCompositeStructure() {
        AnimatedFractalGenerator composite = new AnimatedFractalGenerator();
        assertEquals(0, composite.getGenerators().size());

        composite.addGenerator(builder.build());

        assertEquals(1, composite.getGenerators().size());
        assertNotNull(composite.getGenerators().get(0));
    }

    @Test
    void testZoomAnimationFactory() {
        AnimatedFractalGenerator animation = ZoomAnimationGeneratorFactory.createZoomAnimation(builder, 0.004, 0.9, 5);

        assertEquals(5, animation.getGenerators().size());
    }
}