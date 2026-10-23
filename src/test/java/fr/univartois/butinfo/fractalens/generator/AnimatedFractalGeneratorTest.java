package fr.univartois.butinfo.fractalens.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import fr.univartois.butinfo.fractalens.color.ColorPalette;
import fr.univartois.butinfo.fractalens.complex.sequence.ComplexSequenceType;

/**
 * The AnimatedFractalGeneratorTest class tests the {@link AnimatedFractalGenerator} class.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
class AnimatedFractalGeneratorTest {

    private FractalGeneratorBuilder builder;

    @BeforeEach // before each test
    void setUp() { // creates a valid builder
        builder = new FractalGeneratorBuilder()
                .setSequence(ComplexSequenceType.MANDELBROT) // gives a complex sequence
                .setPalette(ColorPalette.GRAYSCALE); // gives a color palette
    }

    @Test
    void testCompositeStructure() {
        AnimatedFractalGenerator composite = new AnimatedFractalGenerator(); // the composite to test
        assertEquals(0, composite.getGenerators().size()); // the composite is empty
        composite.addGenerator(builder.build()); // adds a generator built with the builder
        assertEquals(1, composite.getGenerators().size()); // the composite contains one generator
        assertNotNull(composite.getGenerators().get(0)); // the generator is not null
    }

    @Test
    void testZoomAnimationFactory() {
        AnimatedFractalGenerator animation = ZoomAnimationGeneratorFactory.createZoomAnimation(builder, 0.004, 0.9);
        assertEquals(5, animation.getGenerators().size()); // all the generators have been created
    }
}