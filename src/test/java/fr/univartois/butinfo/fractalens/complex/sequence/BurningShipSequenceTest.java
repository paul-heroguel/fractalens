package fr.univartois.butinfo.fractalens.complex.sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;
import org.junit.jupiter.api.Test;

/**
 * Test class for {@link BurningShipSequence}.
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
class BurningShipSequenceTest {

    @Test
    void testComputeNext() {
        IComplex initial = new Complex(-1.0, 2.0);
        IComplex constant = new Complex(0.5, -0.5);
        BurningShipSequence sequence = new BurningShipSequence(initial, constant, 10);

        // |Re(-1)| = 1, |Im(2)| = 2 -> (1 + 2i)^2 + (0.5 - 0.5i)
        // (1 + 2i)^2 = 1 - 4 + 4i = -3 + 4i
        // -3 + 4i + 0.5 - 0.5i = -2.5 + 3.5i
        IComplex next = sequence.computeNext(initial);
        IComplex expected = new Complex(-2.5, 3.5);

        assertEquals(expected, next);
    }
}