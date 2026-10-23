package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The GeneralizedBurningShipSequence class represents the generalized Burning Ship
 * sequence: z(n+1) = (|Re(z(n))| + i|Im(z(n))|)^p + c.
 *
 * @author Aissa Bezzaouya
 *
 * @version 0.1.0
 */
public class GeneralizedBurningShipSequence extends AbstractComplexSequence {

    /**
     * The constant complex number c added at each iteration.
     */
    private final IComplex constant;

    /**
     * The power p applied at each iteration.
     */
    private final int power;

    /**
     * Creates a new GeneralizedBurningShipSequence.
     *
     * @param initial The first term of the sequence (z0).
     * @param constant The constant c.
     * @param power The power p (at least 2).
     * @param maxIterations The maximum number of iterations.
     */
    public GeneralizedBurningShipSequence(IComplex initial, IComplex constant, int power, int maxIterations) {
        super(initial, maxIterations);
        this.constant = constant;
        this.power = power;
    }

    /**
     * Computes the next term of the sequence: (|Re(z)| + i|Im(z)|)^p + c.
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

        IComplex result = absComplex;
        for (int i = 1; i < power; i++) {
            result = result.multiply(absComplex);
        }

        return result.add(constant);
    }
}
