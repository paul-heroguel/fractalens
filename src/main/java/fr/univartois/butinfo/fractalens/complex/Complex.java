package fr.univartois.butinfo.fractalens.complex;

/**
 * The Complex class represents a complex number z = a + ib, where a is the real part and
 * b is the imaginary part.
 *
 * @author Aya Khemmou
 *
 * @version 0.1.0
 */
public class Complex implements IComplex {

    /**
     * The real part of this complex number.
     */
    private final double realPart;
    /**
     * The imaginary part of this complex number.
     */
    private final double imaginaryPart;

    /**
     * Creates a new Complex.
     *
     * @param realPart The real part of the complex number.
     * @param imaginaryPart The imaginary part of the complex number.
     */
    public Complex(double realPart, double imaginaryPart) {
        this.realPart = realPart;
        this.imaginaryPart = imaginaryPart;
    }

    /**
     * Gives the real part of this complex number.
     *
     * @return The real part of this complex number.
     */
    @Override
    public double getRealPart() {
        return realPart;
    }

    /**
     * Gives the imaginary part of this complex number.
     *
     * @return The imaginary part of this complex number.
     */
    @Override
    public double getImaginaryPart() {
        return imaginaryPart;
    }

    /**
     * Computes the modulus of this complex number (its distance to 0).
     *
     * @return The modulus of this complex number.
     */
    @Override
    public double abs() {
        return Math.sqrt(
                realPart * realPart + imaginaryPart * imaginaryPart
        );
    }

    /**
     * Computes the opposite of this complex number.
     *
     * @return The opposite of this complex number.
     */
    @Override
    public IComplex negate() {
        return new Complex(-realPart, -imaginaryPart);
    }

    /**
     * Computes the conjugate of this complex number (a - ib).
     *
     * @return The conjugate of this complex number.
     */
    @Override
    public IComplex conjugate() {
        return new Complex(realPart, -imaginaryPart);
    }

    /**
     * Adds another complex number to this one.
     *
     * @param other The complex number to add.
     *
     * @return The sum of the two complex numbers.
     */
    @Override
    public IComplex add(IComplex other) {
        return new Complex(
                realPart + other.getRealPart(),
                imaginaryPart + other.getImaginaryPart()
        );
    }

    /**
     * Subtracts another complex number from this one.
     *
     * @param other The complex number to subtract.
     *
     * @return The difference of the two complex numbers.
     */
    @Override
    public IComplex subtract(IComplex other) {
        return new Complex(
                realPart - other.getRealPart(),
                imaginaryPart - other.getImaginaryPart()
        );
    }

    /**
     * Multiplies this complex number by a real number.
     *
     * @param value The real number to multiply by.
     *
     * @return The product of this complex number and the real number.
     */
    @Override
    public IComplex multiply(double value) {
        return new Complex(
                realPart * value,
                imaginaryPart * value
        );
    }

    /**
     * Multiplies this complex number by another one.
     * A result equal to -0.0 is replaced by 0.0, so that comparisons work as expected.
     *
     * @param other The complex number to multiply by.
     *
     * @return The product of the two complex numbers.
     */
    @Override
    public IComplex multiply(IComplex other) {
        double real = realPart * other.getRealPart()
                - imaginaryPart * other.getImaginaryPart();

        double imaginary = realPart * other.getImaginaryPart()
                + imaginaryPart * other.getRealPart();

        return new Complex(real == 0.0 ? 0.0 : real,
                imaginary == 0.0 ? 0.0 : imaginary);
    }

    /**
     * Divides this complex number by another one.
     *
     * @param other The complex number to divide by.
     *
     * @return The quotient of the two complex numbers.
     */
    @Override
    public IComplex divide(IComplex other) {
        double denominator = other.getRealPart() * other.getRealPart()
                + other.getImaginaryPart() * other.getImaginaryPart();

        double real = (realPart * other.getRealPart()
                + imaginaryPart * other.getImaginaryPart())
                / denominator;

        double imaginary = (imaginaryPart * other.getRealPart()
                - realPart * other.getImaginaryPart())
                / denominator;

        return new Complex(real, imaginary);
    }

    /**
     * Computes this complex number raised to a given power, by multiplying it by itself.
     *
     * @param exponent The power to apply (a positive integer).
     *
     * @return This complex number raised to the given power.
     */
    @Override
    public IComplex power(int exponent) {
        IComplex result = new Complex(1, 0);
        for (int i = 0; i < exponent; i++) {
            result = result.multiply(this);
        }
        return result;
    }

    /**
     * Checks whether this complex number is equal to another object.
     *
     * @param object The object to compare with.
     *
     * @return Whether the object is a complex number with the same real and imaginary parts.
     */
    @Override
    public boolean equals(Object object) {
        return object instanceof IComplex other
                && Double.compare(realPart, other.getRealPart()) == 0
                && Double.compare(imaginaryPart, other.getImaginaryPart()) == 0;
    }

    /**
     * Computes the hash code of this complex number.
     *
     * @return The hash code of this complex number.
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(realPart, imaginaryPart);
    }

    /**
     * Gives a text representation of this complex number, as "a + bi".
     *
     * @return The text representation of this complex number.
     */
    @Override
    public String toString() {
        return realPart + " + " + imaginaryPart + "i";
    }
}
