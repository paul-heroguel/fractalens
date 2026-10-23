package fr.univartois.butinfo.fractalens.complex.sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The MandelbrotGeneralizedSequenceTest class tests the {@link MandelbrotGeneralizedSequence} class.
 *
 * @author Aya Khemmou
 *
 * @version 0.1.0
 */
class MandelbrotGeneralizedSequenceTest {

    @Test
    void testComputeNextWithExponentTwo() {
        IComplex initial = new Complex(1, 1);
        MandelbrotGeneralizedSequence sequence =
                new MandelbrotGeneralizedSequence(initial, 100, 2);

        IComplex previous = new Complex(2, 0);
        IComplex result = sequence.computeNext(previous);

        assertEquals(5.0, result.getRealPart(), 0.0001);
        assertEquals(1.0, result.getImaginaryPart(), 0.0001);
    }

    @Test
    void testComputeNextWithExponentThree() {
        IComplex initial = new Complex(1, 0);
        MandelbrotGeneralizedSequence sequence =
                new MandelbrotGeneralizedSequence(initial, 100, 3);

        IComplex previous = new Complex(2, 0);
        IComplex result = sequence.computeNext(previous);

        assertEquals(9.0, result.getRealPart(), 0.0001);
        assertEquals(0.0, result.getImaginaryPart(), 0.0001);
    }

    @Test
    void testExponentBelowTwoThrowsException() {
        IComplex initial = new Complex(1, 0);

        assertThrows(IllegalArgumentException.class,
                () -> new MandelbrotGeneralizedSequence(initial, 100, 1));
    }
}