package fr.univartois.butinfo.fractalens.complex.sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

class MultiJuliaSequenceTest {

    @Test
    void testMultiJuliaPower3() {
        IComplex z0 = new Complex(2, 0); // terme initial = 2
        IComplex c = new Complex(1, 0); // constante = 1
        MultiJuliaSequence sequence = new MultiJuliaSequence(z0, c, 3, 50); // 2^3 + 1 = 9

        IComplex next = sequence.computeNext(z0);
        assertEquals(9.0, next.getRealPart(), 0.0001); // resutat attendu = 9
        assertEquals(0.0, next.getImaginaryPart(), 0.0001); // partie imaginaire = 0
    }

    @Test
    void testGenericLambdaSequence() {
        IComplex z0 = new Complex(1, 2); // z0 = 1 + 2i
        GenericComplexSequence sequence = new GenericComplexSequence(z0, (z, initial) -> z.add(initial), 50);// utilisation d'une lambda (z, initial) -> z.add(initial)
// le terme suivant doit donner z0+z0
        IComplex next = sequence.computeNext(z0);
        assertEquals(2.0, next.getRealPart(), 0.0001); // partie réelle = 2
        assertEquals(4.0, next.getImaginaryPart(), 0.0001);// partie imaginaire = 4i
        // resultat = 2+4i
        assertNotNull(sequence.iterator());// vérifier que le resultat n'est pas nul
    }
}