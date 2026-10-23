package fr.univartois.butinfo.fractalens.complex.sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.fractalens.complex.Complex;

/**
 * The GeneralizedTricornSequenceTest class tests the {@link GeneralizedTricornSequence} class.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
class GeneralizedTricornSequenceTest {

    @Test
    void testComputeNextWithPower2() {
        IComplexSequence tricorn = new GeneralizedTricornSequence(new Complex(0, 0), new Complex(0, 0), 2, 50);

        // same as the Tricorn sequence: (1 - 2i)^2 = -3 - 4i
        assertEquals(new Complex(-3, -4), tricorn.computeNext(new Complex(1, 2)));
    }

    @Test
    void testComputeNextWithPower3() {
        IComplexSequence tricorn = new GeneralizedTricornSequence(new Complex(0, 0), new Complex(0, 0), 3, 50);

        // conjugate(i) = -i, and (-i)^3 = i
        assertEquals(new Complex(0, 1), tricorn.computeNext(new Complex(0, 1)));
    }

    @Test
    void testComputeNextWithConstant() {
        IComplexSequence tricorn = new GeneralizedTricornSequence(new Complex(0, 0), new Complex(1, 1), 3, 50);

        // (-i)^3 + (1 + i) = 1 + 2i
        assertEquals(new Complex(1, 2), tricorn.computeNext(new Complex(0, 1)));
    }
}
