package fr.univartois.butinfo.fractalens.complex;

/**
 * The ScaleComplexPlane class is a decorator of a complex plane which applies a zoom, by
 * multiplying each complex number by a scale factor.
 *
 * @author Aissa Bezzaouya
 *
 * @version 0.1.0
 */
public class ScaleComplexPlane implements IComplexPlane {

    /**
     * The decorated complex plane.
     */
    private final IComplexPlane plane;

    /**
     * The scale factor applied to the complex numbers.
     */
    private final double scale;

    /**
     * Creates a new ScaleComplexPlane.
     *
     * @param plane The complex plane to decorate.
     * @param scale The scale factor to apply.
     */
    public ScaleComplexPlane(IComplexPlane plane, double scale) {
        this.plane = plane;
        this.scale = scale;
    }

    /**
     * Gives the complex number associated to a pixel, multiplied by the scale factor.
     *
     * @param row The row of the pixel.
     * @param column The column of the pixel.
     *
     * @return The complex number associated to the pixel.
     */
    @Override
    public IComplex asComplex(int row, int column) {
        IComplex original = plane.asComplex(row, column);
        return original.multiply(scale);
    }
}