package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * Represents a generalized Mandelbrot sequence.
 */
public class MandelbrotGeneralizedSequence extends AbstractComplexSequence {

    private final int exponent;

    public MandelbrotGeneralizedSequence(IComplex initialComplex, int maxIterations, int exponent) {
        super(initialComplex, maxIterations);

        if (exponent < 2) {
            throw new IllegalArgumentException("Exponent must be at least 2.");
        }

        this.exponent = exponent;
    }

    @Override
    public IComplex computeNext(IComplex previous) {
        return previous.power(exponent).add(getInitialComplex());


    }
}