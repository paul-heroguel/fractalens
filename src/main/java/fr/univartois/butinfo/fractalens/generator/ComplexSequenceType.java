package fr.univartois.butinfo.fractalens.generator;

import fr.univartois.butinfo.fractalens.complex.IComplex;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.sequence.IComplexSequence;
import fr.univartois.butinfo.fractalens.complex.sequence.MandelbrotSequence;
import fr.univartois.butinfo.fractalens.complex.sequence.TricornSequence;

import java.util.function.BiFunction;

/**
 * Énumération des types de suites complexes disponibles.
 */
public enum ComplexSequenceType {

    MANDELBROT(MandelbrotSequence::new),

    TRICORN((initialComplex, maxIterations) ->
            new TricornSequence(
                    initialComplex,
                    new Complex(0, 0),
                    maxIterations
            ));

    private final BiFunction<IComplex, Integer, IComplexSequence> factory;

    ComplexSequenceType(
            BiFunction<IComplex, Integer, IComplexSequence> factory) {
        this.factory = factory;
    }

    /**
     * Crée une suite complexe du type choisi.
     *
     * @param initialComplex le complexe initial
     * @param maxIterations le nombre maximal d'itérations
     * @return la suite complexe créée
     */
    public IComplexSequence createSequence(
            IComplex initialComplex, int maxIterations) {
        return factory.apply(initialComplex, maxIterations);
    }
}