package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The MultiJuliaSequence class represents the generalized Julia sequence (Multijulia):
 * z(n+1) = z(n)^p + c.
 * It is defined with a lambda expression given to {@link GenericComplexSequence}.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
public class MultiJuliaSequence extends GenericComplexSequence {

    /**
     * Creates a new MultiJuliaSequence.
     *
     * @param z0 The first term of the sequence.
     * @param c The constant c.
     * @param p The power p (at least 2).
     * @param maxIterations The maximum number of iterations.
     */
    public MultiJuliaSequence(IComplex z0, IComplex c, int p, int maxIterations) {
        super(z0, (z, initial) -> z.power(p).add(c), maxIterations);
    }
}