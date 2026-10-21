package fr.univartois.butinfo.fractalens.complex.sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;
import org.junit.jupiter.api.Test;

/**
 * Test class for {@link GeneralizedBurningShipSequence}.
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
class GeneralizedBurningShipSequenceTest {

    @Test
    void testComputeNextWithPowerThree() {
        IComplex initial = new Complex(-1.0, 1.0);
        IComplex constant = new Complex(1.0, 1.0);
        int power = 3;
        GeneralizedBurningShipSequence sequence = new GeneralizedBurningShipSequence(initial, constant, power, 10);

        // |Re(-1)| = 1, |Im(1)| = 1 -> (1 + 1i)^3 + (1 + 1i)
        // (1 + 1i)^3 = -2 + 2i
        // -2 + 2i + 1 + 1i = -1 + 3i
        IComplex next = sequence.computeNext(initial);
        IComplex expected = new Complex(-1.0, 3.0);

        assertEquals(expected, next);
    }
}