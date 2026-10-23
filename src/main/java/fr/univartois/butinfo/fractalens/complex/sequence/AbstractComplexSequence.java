package fr.univartois.butinfo.fractalens.complex.sequence;

import java.util.Iterator;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The AbstractComplexSequence class is the parent class of the complex sequences defined
 * by a first term and a maximum number of iterations.
 * It provides the iterator over the terms, so that the subclasses only have to define how
 * to compute the next term (Template Method design pattern).
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
public abstract class AbstractComplexSequence implements IComplexSequence {

    /**
     * The first term of the sequence (z0).
     */
    private final IComplex initialComplex;

    /**
     * The maximum number of iterations to perform.
     */
    private final int maxIterations;

    /**
     * Creates a new AbstractComplexSequence.
     *
     * @param initialComplex The first term of the sequence (z0).
     * @param maxIterations The maximum number of iterations to perform.
     */
    protected AbstractComplexSequence(IComplex initialComplex, int maxIterations) {
        this.initialComplex = initialComplex;
        this.maxIterations = maxIterations;
    }

    /**
     * Gives the first term of the sequence.
     *
     * @return The first term of the sequence (z0).
     */
    public IComplex getInitialComplex() {
        return initialComplex;
    }

    /**
     * Gives the maximum number of iterations to perform.
     *
     * @return The maximum number of iterations.
     */
    public int getMaxIterations() {
        return maxIterations;
    }

    /**
     * Gives an iterator over the terms of this sequence.
     *
     * @return An iterator over the terms of this sequence.
     */
    @Override
    public Iterator<IComplex> iterator() {
        return new ComplexSequenceIterator(this, initialComplex, maxIterations);
    }
}