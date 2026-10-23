package fr.univartois.butinfo.fractalens.complex.sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The MultiJuliaSequenceTest class tests the {@link MultiJuliaSequence} class.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
class MultiJuliaSequenceTest {

    @Test
    void testMultiJuliaPower3() {
        IComplex z0 = new Complex(2, 0); // first term = 2
        IComplex c = new Complex(1, 0); // constant = 1
        MultiJuliaSequence sequence = new MultiJuliaSequence(z0, c, 3, 50); // 2^3 + 1 = 9

        IComplex next = sequence.computeNext(z0);
        assertEquals(9.0, next.getRealPart(), 0.0001); // expected result = 9
        assertEquals(0.0, next.getImaginaryPart(), 0.0001); // imaginary part = 0
    }

    @Test
    void testGenericLambdaSequence() {
        IComplex z0 = new Complex(1, 2); // z0 = 1 + 2i
        GenericComplexSequence sequence = new GenericComplexSequence(z0, (z, initial) -> z.add(initial), 50); // lambda expression (z, initial) -> z.add(initial)
// the next term must be z0 + z0
        IComplex next = sequence.computeNext(z0);
        assertEquals(2.0, next.getRealPart(), 0.0001); // real part = 2
        assertEquals(4.0, next.getImaginaryPart(), 0.0001); // imaginary part = 4
        // result = 2 + 4i
        assertNotNull(sequence.iterator()); // the iterator is not null
    }
}