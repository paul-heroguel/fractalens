package fr.univartois.butinfo.fractalens.complex.sequence;

import java.util.function.BiFunction;

import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The ComplexSequenceType enumeration lists all the complex sequences implemented in
 * the library, so that they can be easily chosen by their name.
 * Each constant provides the function creating the corresponding sequence from its first
 * term and the maximum number of terms to compute.
 *
 * @author Paul Heroguel
 * @version 0.1.0
 */
public enum ComplexSequenceType {

    /**
     * The Julia sequence: z(n+1) = z(n)^2 + c.
     */
    JULIA((z0, nbTerms) -> new JuliaSequence(
            z0, new Complex(ComplexSequenceType.JULIA_REAL_PART, ComplexSequenceType.JULIA_IMAGINARY_PART), nbTerms)),

    /**
     * The Julia sequence with another constant: z(n+1) = z(n)^2 + c, with
     * c = 0.285 + 0.01i.
     */
    JULIA_SPIRAL((z0, nbTerms) -> new JuliaSequence(
            z0, new Complex(ComplexSequenceType.SPIRAL_REAL_PART, ComplexSequenceType.SPIRAL_IMAGINARY_PART), nbTerms)),

    /**
     * The Mandelbrot sequence: z(n+1) = z(n)^2 + z0.
     */
    MANDELBROT(MandelbrotSequence::new),

    /**
     * The Multijulia sequence: z(n+1) = z(n)^p + c.
     */
    MULTI_JULIA((z0, nbTerms) -> new MultiJuliaSequence(
            z0, new Complex(ComplexSequenceType.JULIA_REAL_PART, ComplexSequenceType.JULIA_IMAGINARY_PART), ComplexSequenceType.GENERALIZED_POWER, nbTerms)),

    /**
     * The Multibrot sequence: z(n+1) = z(n)^p + z0.
     */
    MULTIBROT((z0, nbTerms) -> new MandelbrotGeneralizedSequence(
            z0, nbTerms, ComplexSequenceType.GENERALIZED_POWER)),

    /**
     * The Burning Ship sequence: z(n+1) = (|Re(z(n))| + i|Im(z(n))|)^2 + z0.
     */
    BURNING_SHIP((z0, nbTerms) -> new BurningShipSequence(z0, z0, nbTerms)),

    /**
     * The generalized Burning Ship sequence: z(n+1) = (|Re(z(n))| + i|Im(z(n))|)^p + z0.
     */
    GENERALIZED_BURNING_SHIP((z0, nbTerms) -> new GeneralizedBurningShipSequence(
            z0, z0, ComplexSequenceType.GENERALIZED_POWER, nbTerms)),

    /**
     * The Tricorn sequence: z(n+1) = conjugate(z(n))^2 + z0.
     */
    TRICORN((z0, nbTerms) -> new TricornSequence(z0, z0, nbTerms)),

    /**
     * The generalized Tricorn sequence: z(n+1) = conjugate(z(n))^p + z0.
     */
    GENERALIZED_TRICORN((z0, nbTerms) -> new GeneralizedTricornSequence(
            z0, z0, ComplexSequenceType.GENERALIZED_POWER, nbTerms)),

    /**
     * A cubic sequence defined with a lambda expression: z(n+1) = z(n)^3 + c.
     */
    CUBIC((z0, nbTerms) -> new GenericComplexSequence(z0,
            (previous, first) -> previous.multiply(previous).multiply(previous)
                    .add(new Complex(ComplexSequenceType.CUBIC_REAL_PART,
                            ComplexSequenceType.CUBIC_IMAGINARY_PART)),
            nbTerms));

    /**
     * The real part of the constant c used for the Julia and Multijulia sequences.
     */
    private static final double JULIA_REAL_PART = -0.4;

    /**
     * The imaginary part of the constant c used for the Julia and Multijulia sequences.
     */
    private static final double JULIA_IMAGINARY_PART = 0.6;

    /**
     * The real part of the constant c used for the Julia spiral sequence.
     */
    private static final double SPIRAL_REAL_PART = 0.285;

    /**
     * The imaginary part of the constant c used for the Julia spiral sequence.
     */
    private static final double SPIRAL_IMAGINARY_PART = 0.01;

    /**
     * The real part of the constant c used for the cubic sequence.
     */
    private static final double CUBIC_REAL_PART = -0.5;

    /**
     * The imaginary part of the constant c used for the cubic sequence.
     */
    private static final double CUBIC_IMAGINARY_PART = 0.55;

    /**
     * The power used for the generalized sequences.
     */
    private static final int GENERALIZED_POWER = 3;

    /**
     * The function creating the sequence from its first term and the maximum number of
     * terms to compute.
     */
    private final BiFunction<IComplex, Integer, IComplexSequence> sequenceFactory;

    /**
     * Creates a new ComplexSequenceType.
     *
     * @param sequenceFactory The function creating the sequence from its first term and
     *        the maximum number of terms to compute.
     */
    ComplexSequenceType(BiFunction<IComplex, Integer, IComplexSequence> sequenceFactory) {
        this.sequenceFactory = sequenceFactory;
    }

    /**
     * Gives the function creating the sequence from its first term and the maximum number
     * of terms to compute.
     *
     * @return The function creating the sequence.
     */
    public BiFunction<IComplex, Integer, IComplexSequence> getSequenceFactory() {

        return sequenceFactory;
    }
}
