package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The MandelbrotSequence class represents the Mandelbrot sequence: z(n+1) = z(n)^2 + z0.
 *
 * @author Aya Khemmou
 *
 * @version 0.1.0
 */
public class MandelbrotSequence extends AbstractComplexSequence {

    /**
     * Creates a new MandelbrotSequence.
     *
     * @param initialComplex The first term of the sequence (z0).
     * @param maxIterations The maximum number of iterations.
     */
    public MandelbrotSequence(IComplex initialComplex, int maxIterations) {
        super(initialComplex, maxIterations);
    }

    /**
     * Computes the next term of the sequence: z^2 + z0.
     *
     * @param previous The previous term of the sequence.
     *
     * @return The next term of the sequence.
     */
    @Override
    public IComplex computeNext(IComplex previous) {
        return previous.multiply(previous).add(getInitialComplex());
    }
}