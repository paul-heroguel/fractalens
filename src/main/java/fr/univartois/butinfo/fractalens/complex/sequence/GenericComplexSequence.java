package fr.univartois.butinfo.fractalens.complex.sequence;

import java.util.Iterator;
import java.util.function.BinaryOperator;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * Generic implementation of a complex sequence using a BinaryOperator lambda.
 */
public class GenericComplexSequence implements IComplexSequence {

    private final IComplex z0;
    private final BinaryOperator<IComplex> nextFunction;
    private final int maxIterations;

    /**
     * Constructs a generic complex sequence.
     *
     * @param z0 The initial complex term.
     * @param nextFunction The BinaryOperator lambda (z, z0) -> z_{n+1}.
     * @param maxIterations The maximum number of iterations.
     */
    public GenericComplexSequence(IComplex z0, BinaryOperator<IComplex> nextFunction, int maxIterations) {
        this.z0 = z0;
        this.nextFunction = nextFunction;
        this.maxIterations = maxIterations;
    }

    @Override
    public IComplex computeNext(IComplex previous) {
        return nextFunction.apply(previous, z0);
    }

    @Override
    public Iterator<IComplex> iterator() {
        return new ComplexSequenceIterator(this, z0, maxIterations);
    }
}