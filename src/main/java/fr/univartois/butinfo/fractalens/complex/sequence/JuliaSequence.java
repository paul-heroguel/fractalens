package fr.univartois.butinfo.fractalens.complex.sequence;

import java.util.Iterator;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The JuliaSequence class represents a complex sequence defining a Julia fractal.
 * The sequence is defined by the recurrence relation: z_{n+1} = z_n^2 + c
 * where c is a fixed complex constant and z_0 is the initial complex point.
 */
public class JuliaSequence implements IComplexSequence {

    /**
     * The initial complex number z_0.
     */
    private final IComplex initialComplex;

    /**
     * The fixed complex constant c.
     */
    private final IComplex constant;

    /**
     * The maximum number of iterations.
     */
    private final int maxIterations;

    /**
     * Creates a new Julia sequence.
     *
     * @param initialComplex The initial complex number z_0.
     * @param constant The constant complex number c.
     * @param maxIterations The maximum number of iterations allowed.
     */
    public JuliaSequence(IComplex initialComplex, IComplex constant, int maxIterations) {
        this.initialComplex = initialComplex;
        this.constant = constant;
        this.maxIterations = maxIterations;
    }

    /**
     * Computes the next term of the Julia sequence: f(z) = z^2 + c
     *
     * @param previous The previous term in the sequence (z_n).
     * @return The next term in the sequence (z_{n+1}).
     */
    @Override
    public IComplex computeNext(IComplex previous) {
        return previous.multiply(previous).add(constant);
    }

    /**
     * Returns the initial complex number z_0.
     *
     * @return The initial term z_0.
     */

    public IComplex getInitialComplex() {
        return initialComplex;
    }

    /**
     * Returns the maximum number of iterations for this sequence.
     *
     * @return The maximum iterations limit.
     */
    public int getMaxIterations() {
        return maxIterations;
    }

    /**
     * Returns an iterator over the terms of this sequence.
     *
     * @return A new iterator for this sequence.
     */
    @Override
    public Iterator<IComplex> iterator() {
        return null;
    }
}