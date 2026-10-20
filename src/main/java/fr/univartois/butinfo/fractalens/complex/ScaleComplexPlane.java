package fr.univartois.butinfo.fractalens.complex;

/**
 * The ScaleComplexPlane class decorates an IComplexPlane to apply a zoom factor.
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
public class ScaleComplexPlane implements IComplexPlane {

    /**
     * The decorated complex plane.
     */
    private final IComplexPlane plane;

    /**
     * The zoom scale factor.
     */
    private final double scale;

    /**
     * Constructs a new ScaleComplexPlane.
     *
     * @param plane The complex plane to decorate.
     * @param scale The zoom factor to apply.
     */
    public ScaleComplexPlane(IComplexPlane plane, double scale) {
        this.plane = plane;
        this.scale = scale;
    }

    @Override
    public IComplex asComplex(int row, int column) {
        IComplex original = plane.asComplex(row, column);
        return original.multiply(scale);
    }
}