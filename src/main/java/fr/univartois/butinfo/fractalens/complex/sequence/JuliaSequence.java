package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.IComplex;


public class JuliaSequence extends AbstractComplexSequence {


    private final IComplex constant;

    public JuliaSequence(IComplex initialComplex, IComplex constant, int maxIterations) {
        super(initialComplex, maxIterations);
        this.constant = constant;
    }

    @Override
    public IComplex computeNext(IComplex previous) {
        return previous.multiply(previous).add(constant);
    }
}