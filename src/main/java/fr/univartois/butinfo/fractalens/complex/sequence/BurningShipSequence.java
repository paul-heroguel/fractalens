package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The BurningShipSequence class represents the Burning Ship sequence:
 * z(n+1) = (|Re(z(n))| + i|Im(z(n))|)^2 + c.
 *
 * @author Aissa Bezzaouya
 *
 * @version 0.1.0
 */
public class BurningShipSequence extends AbstractComplexSequence {

    /**
     * The constant complex number c added at each iteration.
     */
    private final IComplex constant;

    /**
     * Creates a new BurningShipSequence.
     *
     * @param initial The first term of the sequence (z0).
     * @param constant The constant c.
     * @param maxIterations The maximum number of iterations.
     */
    public BurningShipSequence(IComplex initial, IComplex constant, int maxIterations) {
        super(initial, maxIterations);
        this.constant = constant;
    }

    /**
     * Computes the next term of the sequence: (|Re(z)| + i|Im(z)|)^2 + c.
     *
     * @param previous The previous term of the sequence.
     *
     * @return The next term of the sequence.
     */
    @Override
    public IComplex computeNext(IComplex previous) {
        double absReal = Math.abs(previous.getRealPart());
        double absImag = Math.abs(previous.getImaginaryPart());
        IComplex absComplex = new Complex(absReal, absImag);
        return absComplex.multiply(absComplex).add(constant);
    }
}