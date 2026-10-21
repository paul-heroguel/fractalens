package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * Represents the Burning Ship complex sequence.
 * Formula: z_{n+1} = (|Re(z_n)| + i * |Im(z_n)|)^2 + c
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
public class BurningShipSequence extends AbstractComplexSequence {

    /**
     * The constant complex number c added at each iteration.
     */
    private final IComplex constant;

    /**
     * Constructs a new BurningShipSequence.
     *
     * @param initial The initial term z0.
     * @param constant The constant c.
     * @param maxIterations The maximum number of iterations.
     */
    public BurningShipSequence(IComplex initial, IComplex constant, int maxIterations) {
        super(initial, maxIterations);
        this.constant = constant;
    }

    @Override
    public IComplex computeNext(IComplex previous) {
        double absReal = Math.abs(previous.getRealPart());
        double absImag = Math.abs(previous.getImaginaryPart());
        IComplex absComplex = new Complex(absReal, absImag);
        return absComplex.multiply(absComplex).add(constant);
    }
}