package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * Implementation of the generalized Julia sequence (MultiJulia: z_{n+1} = z_n^p + c).
 */
public class MultiJuliaSequence extends GenericComplexSequence {

    /**
     * Constructs a MultiJulia sequence.
     *
     * @param z0 The initial complex term.
     * @param c The constant complex parameter.
     * @param p The power exponent (p >= 2).
     * @param maxIterations The maximum number of iterations.
     */
    public MultiJuliaSequence(IComplex z0, IComplex c, int p, int maxIterations) {
        super(z0, (z, initial) -> z.power(p).add(c), maxIterations);
        // utilisation expression lambda (z, z0) -> z.multiply(z).add(z0)
        // (z, initial)-z.power(p).add(c)
    }
}