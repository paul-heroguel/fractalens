package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * Represents the Tricorn (or Mandelbar) complex sequence.
 * Formula: z_{n+1} = (conjugate(z_n))^2 + c
 *
 * @author Paul Heroguel
 * @version 0.1.0
 */
public class TricornSequence extends AbstractComplexSequence {

    /**
     * The constant complex number c added at each iteration.
     */
    private final IComplex constant;

    /**
     * Constructs a new TricornSequence.
     *
     * @param initialComplex The initial term z0.
     * @param constant The constant c.
     * @param maxIterations The maximum number of iterations.
     */
    public TricornSequence(IComplex initialComplex, IComplex constant, int maxIterations) {
        super(initialComplex, maxIterations);
        this.constant = constant;
    }

    /**
     * Computes the next term of the sequence: conjugate(z)^2 + c.
     *
     * @param previous The previous term of the sequence.
     *
     * @return The next term of the sequence.
     */
    @Override
    public IComplex computeNext(IComplex previous) {
        IComplex conjugate = previous.conjugate();
        return conjugate.multiply(conjugate).add(constant);
    }
}
