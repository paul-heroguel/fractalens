package fr.univartois.butinfo.fractalens.complex;

/**
 * Represents a complex number.
 */
public class Complex implements IComplex {

    private final double realPart;
    private final double imaginaryPart;

    public Complex(double realPart, double imaginaryPart) {
        this.realPart = realPart;
        this.imaginaryPart = imaginaryPart;
    }

    @Override
    public double getRealPart() {
        return realPart;
    }

    @Override
    public double getImaginaryPart() {
        return imaginaryPart;
    }

    @Override
    public double abs() {
        return Math.sqrt(
                realPart * realPart + imaginaryPart * imaginaryPart
        );
    }

    @Override
    public IComplex negate() {
        return new Complex(-realPart, -imaginaryPart);
    }

    @Override
    public IComplex conjugate() {
        return new Complex(realPart, -imaginaryPart);
    }

    @Override
    public IComplex add(IComplex other) {
        return new Complex(
                realPart + other.getRealPart(),
                imaginaryPart + other.getImaginaryPart()
        );
    }

    @Override
    public IComplex subtract(IComplex other) {
        return new Complex(
                realPart - other.getRealPart(),
                imaginaryPart - other.getImaginaryPart()
        );
    }

    @Override
    public IComplex multiply(double value) {
        return new Complex(
                realPart * value,
                imaginaryPart * value
        );
    }

    @Override
    public IComplex multiply(IComplex other) {
        double real = realPart * other.getRealPart()
                - imaginaryPart * other.getImaginaryPart();

        double imaginary = realPart * other.getImaginaryPart()
                + imaginaryPart * other.getRealPart();

        return new Complex(real == 0.0 ? 0.0 : real,
                imaginary == 0.0 ? 0.0 : imaginary);
    }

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

    @Override
    public IComplex power(int exponent) {
        IComplex result = new Complex(1, 0);
        for (int i = 0; i < exponent; i++) {
            result = result.multiply(this);
        }
        return result;
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof IComplex other
                && Double.compare(realPart, other.getRealPart()) == 0
                && Double.compare(imaginaryPart, other.getImaginaryPart()) == 0;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(realPart, imaginaryPart);
    }

    @Override
    public String toString() {
        return realPart + " + " + imaginaryPart + "i";
    }



}