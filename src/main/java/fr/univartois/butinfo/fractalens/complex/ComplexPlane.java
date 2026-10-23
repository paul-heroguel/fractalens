package fr.univartois.butinfo.fractalens.complex;

/**
 * The ComplexPlane class associates a complex number to each pixel of an image, the plane
 * being centered on 0.
 *
 * @author Aissa Bezzaouya
 *
 * @version 0.1.0
 */
public class ComplexPlane implements IComplexPlane {

    /**
     * The width of the image, measured in pixels.
     */
    private final int width;

    /**
     * The height of the image, measured in pixels.
     */
    private final int height;

    /**
     * Creates a new ComplexPlane.
     *
     * @param width The width of the image, measured in pixels.
     * @param height The height of the image, measured in pixels.
     */
    public ComplexPlane(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Gives the complex number associated to a pixel: a = column - width / 2 and
     * b = height / 2 - row.
     *
     * @param row The row of the pixel.
     * @param column The column of the pixel.
     *
     * @return The complex number associated to the pixel.
     */
    @Override
    public IComplex asComplex(int row, int column) {
        double real = column - (width / 2.0);
        double imaginary = (height / 2.0) - row;
        return new Complex(real, imaginary);
    }
}