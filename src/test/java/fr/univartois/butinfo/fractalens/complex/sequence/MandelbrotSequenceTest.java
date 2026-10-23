package fr.univartois.butinfo.fractalens.complex.sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The MandelbrotSequenceTest class tests the {@link MandelbrotSequence} class.
 *
 * @author Aya Khemmou
 *
 * @version 0.1.0
 */
class MandelbrotSequenceTest {

    @Test
    void testComputeNext() {
        IComplex initial = new Complex(1, 1);
        MandelbrotSequence sequence = new MandelbrotSequence(initial, 100);

        IComplex previous = new Complex(2, 0);
        IComplex result = sequence.computeNext(previous);

        assertEquals(5.0, result.getRealPart(), 0.0001);
        assertEquals(1.0, result.getImaginaryPart(), 0.0001);
    }

    @Test
    void testComputeNextWithZero() {
        IComplex initial = new Complex(0, 0);
        MandelbrotSequence sequence = new MandelbrotSequence(initial, 100);

        IComplex previous = new Complex(0, 0);
        IComplex result = sequence.computeNext(previous);

        assertEquals(0.0, result.getRealPart(), 0.0001);
        assertEquals(0.0, result.getImaginaryPart(), 0.0001);
    }
}