package fr.univartois.butinfo.fractalens.complex.sequence;

import java.util.Iterator;
import fr.univartois.butinfo.fractalens.complex.IComplex;


public abstract class AbstractComplexSequence implements IComplexSequence {


    private final IComplex initialComplex;

    private final int maxIterations;

    protected AbstractComplexSequence(IComplex initialComplex, int maxIterations) {
        this.initialComplex = initialComplex;
        this.maxIterations = maxIterations;
    }

    public IComplex getInitialComplex() {
        return initialComplex;
    }

    public int getMaxIterations() {
        return maxIterations;
    }

    @Override
    public Iterator<IComplex> iterator() {
        return null; // À remplacer par new ComplexSequenceIterator(this) une fois disponible
    }
}