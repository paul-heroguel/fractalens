package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The MandelbrotGeneralizedSequence class represents the generalized Mandelbrot sequence
 * (Multibrot): z(n+1) = z(n)^p + z0.
 *
 * @author Aya Khemmou
 *
 * @version 0.1.0
 */
public class MandelbrotGeneralizedSequence extends AbstractComplexSequence {

    /**
     * The power p applied at each iteration.
     */
    private final int exponent;

    /**
     * Creates a new MandelbrotGeneralizedSequence.
     *
     * @param initialComplex The first term of the sequence (z0).
     * @param maxIterations The maximum number of iterations.
     * @param exponent The power p (at least 2).
     *
     * @throws IllegalArgumentException If the power is less than 2.
     */
    public MandelbrotGeneralizedSequence(IComplex initialComplex, int maxIterations, int exponent) {
        super(initialComplex, maxIterations);

        if (exponent < 2) {
            throw new IllegalArgumentException("Exponent must be at least 2.");
        }

        this.exponent = exponent;
    }

    /**
     * Computes the next term of the sequence: z^p + z0.
     *
     * @param previous The previous term of the sequence.
     *
     * @return The next term of the sequence.
     */
    @Override
    public IComplex computeNext(IComplex previous) {
        return previous.power(exponent).add(getInitialComplex());
    }
}