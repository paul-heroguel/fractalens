package fr.univartois.butinfo.fractalens.complex.sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Iterator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * Unit tests for the JuliaSequence class.
 */
class JuliaSequenceTest {

    private IComplex z0;
    private IComplex c;
    private JuliaSequence sequence;

    @BeforeEach
    void setUp() {
        z0 = new Complex(1.0, 1.0);
        c = new Complex(-0.4, 0.6);
        sequence = new JuliaSequence(z0, c, 100);
    }

    @Test
    void testGetInitialComplex() {
        assertEquals(z0, sequence.getInitialComplex());
    }

    @Test
    void testGetMaxIterations() {
        assertEquals(100, sequence.getMaxIterations());
    }

    @Test
    void testComputeNext() {
        IComplex next = sequence.computeNext(z0);
        assertNotNull(next);
        assertEquals(-0.4, next.getRealPart(), 0.001);
        assertEquals(2.6, next.getImaginaryPart(), 0.001);
    }

    @Test
    void testIterator() {
        Iterator<IComplex> it = sequence.iterator();
        assertNotNull(it);
        assertTrue(it.hasNext());
    }
}