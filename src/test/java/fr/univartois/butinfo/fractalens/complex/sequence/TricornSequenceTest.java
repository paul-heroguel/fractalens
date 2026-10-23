package fr.univartois.butinfo.fractalens.complex.sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The TricornSequenceTest class tests the {@link TricornSequence} class.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
class TricornSequenceTest {

    @Test
    void testComputeNext() {
        IComplexSequence tricorn = new TricornSequence(new Complex(0, 0), new Complex(0, 0), 50);

        // conjugate(1 + 2i) = 1 - 2i, and (1 - 2i)^2 = -3 - 4i
        assertEquals(new Complex(-3, -4), tricorn.computeNext(new Complex(1, 2)));
    }

    @Test
    void testComputeNextWithConstant() {
        IComplexSequence tricorn = new TricornSequence(new Complex(0, 0), new Complex(1, 1), 50);

        // (1 - 2i)^2 + (1 + i) = -2 - 3i
        assertEquals(new Complex(-2, -3), tricorn.computeNext(new Complex(1, 2)));
    }

    @Test
    void testIterator() {
        IComplexSequence tricorn = new TricornSequence(new Complex(0, 0), new Complex(0, 0), 50);
        int nbIterations = 0;

        for (IComplex term : tricorn) {
            nbIterations++;
        }

        assertEquals(50, nbIterations);
    }
}
