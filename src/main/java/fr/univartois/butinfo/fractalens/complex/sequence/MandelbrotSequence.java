package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.IComplex;

public class MandelbrotSequence extends AbstractComplexSequence {

    public MandelbrotSequence(IComplex initialComplex, int maxIterations) {
        super(initialComplex, maxIterations);
    }

    @Override
    public IComplex computeNext(IComplex previous) {
        return previous.multiply(previous).add(getInitialComplex());
    }
}