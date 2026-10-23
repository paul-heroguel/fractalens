package fr.univartois.butinfo.fractalens.complex.sequence;

import java.util.Iterator;
import java.util.function.BinaryOperator;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The GenericComplexSequence class represents any complex sequence, whose next term is
 * computed by a lambda expression given when the sequence is created.
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
public class GenericComplexSequence implements IComplexSequence {

    /**
     * The first term of the sequence.
     */
    private final IComplex z0;

    /**
     * The function computing the next term from the previous term and the first term.
     */
    private final BinaryOperator<IComplex> nextFunction;

    /**
     * The maximum number of iterations to perform.
     */
    private final int maxIterations;

    /**
     * Creates a new GenericComplexSequence.
     *
     * @param z0 The first term of the sequence.
     * @param nextFunction The function computing the next term from the previous term
     *        and the first term.
     * @param maxIterations The maximum number of iterations.
     */
    public GenericComplexSequence(IComplex z0, BinaryOperator<IComplex> nextFunction, int maxIterations) {
        this.z0 = z0;
        this.nextFunction = nextFunction;
        this.maxIterations = maxIterations;
    }

    /**
     * Computes the next term of the sequence: the result of the lambda expression.
     *
     * @param previous The previous term of the sequence.
     *
     * @return The next term of the sequence.
     */
    @Override
    public IComplex computeNext(IComplex previous) {
        return nextFunction.apply(previous, z0);
    }

    /**
     * Gives an iterator over the terms of this sequence.
     *
     * @return An iterator over the terms of this sequence.
     */
    @Override
    public Iterator<IComplex> iterator() {
        return new ComplexSequenceIterator(this, z0, maxIterations);
    }
}