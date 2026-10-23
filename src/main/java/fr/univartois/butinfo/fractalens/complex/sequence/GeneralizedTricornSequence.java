package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * Represents the Generalized Tricorn complex sequence with exponent p.
 * Formula: z_{n+1} = (conjugate(z_n))^power + c
 *
 * @author Paul Heroguel
 * @version 0.1.0
 */
public class GeneralizedTricornSequence extends AbstractComplexSequence {

    /**
     * The constant complex number c added at each iteration.
     */
    private final IComplex constant;

    /**
     * The power applied to the conjugate of the previous term.
     */
    private final int power;

    /**
     * Constructs a new GeneralizedTricornSequence.
     *
     * @param initialComplex The initial term z0.
     * @param constant The constant c.
     * @param power The power p.
     * @param maxIterations The maximum number of iterations.
     */
    public GeneralizedTricornSequence(IComplex initialComplex, IComplex constant, int power, int maxIterations) {
        super(initialComplex, maxIterations);
        this.constant = constant;
        this.power = power;
    }

    /**
     * Computes the next term of the sequence: conjugate(z)^p + c.
     *
     * @param previous The previous term of the sequence.
     *
     * @return The next term of the sequence.
     */
    @Override
    public IComplex computeNext(IComplex previous) {

        return previous.conjugate().power(power).add(constant);
    }
}
