package fr.univartois.butinfo.fractalens.complex.sequence;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * Represents the Generalized Burning Ship complex sequence with exponent p.
 * Formula: z_{n+1} = (|Re(z_n)| + i * |Im(z_n)|)^power + c
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
public class GeneralizedBurningShipSequence extends AbstractComplexSequence {

    /**
     * The constant complex number c added at each iteration.
     */
    private final IComplex constant;

    /**
     * The power/exponent applied to the absolute complex number.
     */
    private final int power;

    /**
     * Constructs a new GeneralizedBurningShipSequence.
     *
     * @param initial       The initial term z0.
     * @param constant      The constant c.
     * @param power         The exponent power p (p >= 2).
     * @param maxIterations The maximum number of iterations.
     */
    public GeneralizedBurningShipSequence(IComplex initial, IComplex constant, int power, int maxIterations) {
        super(initial, maxIterations);
        this.constant = constant;
        this.power = power;
    }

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

