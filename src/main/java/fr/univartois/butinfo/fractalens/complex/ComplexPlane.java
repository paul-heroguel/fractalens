package fr.univartois.butinfo.fractalens.complex;

/**
 * The ComplexPlane class implements the IComplexPlane interface.
 * It maps a pixel position (row, column) in an image of given dimensions
 * to a complex number in the complex plane.
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
public class ComplexPlane implements IComplexPlane {

    /**
     * The width of the image in pixels.
     */
    private final int width;

    /**
     * The height of the image in pixels.
     */
    private final int height;

    /**
     * Constructs a new ComplexPlane with specified dimensions.
     *
     * @param width  The width of the image.
     * @param height The height of the image.
     */
    public ComplexPlane(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Determines the complex number corresponding to a pixel at a given position in an image.
     *
     * @param row    The row of the pixel in the image.
     * @param column The column of the pixel in the image.
     * @return The complex number at the given position.
     */
    @Override
    public IComplex asComplex(int row, int column) {
        double real = column - (width / 2.0);
        double imaginary = (height / 2.0) - row;
        return new Complex(real, imaginary);
    }
}