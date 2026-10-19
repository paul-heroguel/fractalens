package fr.univartois.butinfo.fractalens.complex;

public class ComplexPlane implements IComplexPlane {

    private final int width;

    private final int height;

    /**
     * Constructs a new ComplexPlane with specified dimensions.
     * @param width  The width of the image.
     * @param height The height of the image.
     */
    public ComplexPlane(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Determines the complex number corresponding to a pixel at a given position in an image.
     * @return The complex number at the given position.
     */
    @Override
    public IComplex asComplex(int row, int column) {
        double real = column - (width / 2.0);
        double imaginary = (height / 2.0) - row;
        return new Complex(real, imaginary);
    }
}