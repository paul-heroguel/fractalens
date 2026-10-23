package fr.univartois.butinfo.fractalens.complex.sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The ComplexSequenceTypeTest class tests the {@link ComplexSequenceType} class.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
class ComplexSequenceTypeTest {

    private static IComplexSequence create(ComplexSequenceType type) {
        return type.getSequenceFactory().apply(new Complex(0, 0), 50);
    }

    @Test
    void testCreatesTheRightSequences() {
        assertInstanceOf(JuliaSequence.class, create(ComplexSequenceType.JULIA));
        assertInstanceOf(MandelbrotSequence.class, create(ComplexSequenceType.MANDELBROT));
        assertInstanceOf(MultiJuliaSequence.class, create(ComplexSequenceType.MULTI_JULIA));
        assertInstanceOf(MandelbrotGeneralizedSequence.class, create(ComplexSequenceType.MULTIBROT));
        assertInstanceOf(BurningShipSequence.class, create(ComplexSequenceType.BURNING_SHIP));
        assertInstanceOf(GeneralizedBurningShipSequence.class, create(ComplexSequenceType.GENERALIZED_BURNING_SHIP));
        assertInstanceOf(TricornSequence.class, create(ComplexSequenceType.TRICORN));
        assertInstanceOf(GeneralizedTricornSequence.class, create(ComplexSequenceType.GENERALIZED_TRICORN));
        assertInstanceOf(GenericComplexSequence.class, create(ComplexSequenceType.CUBIC));
    }

    @Test
    void testJuliaUsesItsConstant() {
        IComplexSequence julia = create(ComplexSequenceType.JULIA);

        // 0^2 + (-0.4 + 0.6i) = -0.4 + 0.6i
        assertEquals(new Complex(-0.4, 0.6), julia.computeNext(new Complex(0, 0)));
    }

    @Test
    void testCubicUsesItsConstant() {
        IComplexSequence cubic = create(ComplexSequenceType.CUBIC);

        // 0^3 + (-0.5 + 0.55i) = -0.5 + 0.55i
        assertEquals(new Complex(-0.5, 0.55), cubic.computeNext(new Complex(0, 0)));
    }

    @Test
    void testNumberOfTerms() {
        IComplexSequence mandelbrot = create(ComplexSequenceType.MANDELBROT);
        int nbIterations = 0;

        // z0 = 0 never diverges for Mandelbrot, so all the 50 terms are computed
        for (IComplex term : mandelbrot) {
            nbIterations++;
        }

        assertEquals(50, nbIterations);
    }
}
