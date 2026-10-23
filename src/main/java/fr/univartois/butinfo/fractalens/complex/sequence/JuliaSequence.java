package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The JuliaSequence class represents the Julia sequence: z(n+1) = z(n)^2 + c.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
public class JuliaSequence extends AbstractComplexSequence {

    /**
     * The constant c added at each iteration.
     */
    private final IComplex constant;

    /**
     * Creates a new JuliaSequence.
     *
     * @param initialComplex The first term of the sequence (z0).
     * @param constant The constant c.
     * @param maxIterations The maximum number of iterations.
     */
    public JuliaSequence(IComplex initialComplex, IComplex constant, int maxIterations) {
        super(initialComplex, maxIterations);
        this.constant = constant;
    }

    /**
     * Computes the next term of the sequence: z^2 + c.
     *
     * @param previous The previous term of the sequence.
     *
     * @return The next term of the sequence.
     */
    @Override
    public IComplex computeNext(IComplex previous) {
        return previous.multiply(previous).add(constant);
    }
}