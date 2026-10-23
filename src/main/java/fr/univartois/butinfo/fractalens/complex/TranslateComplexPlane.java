package fr.univartois.butinfo.fractalens.complex;

/**
 * The TranslateComplexPlane class is a decorator of a complex plane which changes the
 * center of the image, by adding an offset to each complex number.
 *
 * @author Aissa Bezzaouya
 *
 * @version 0.1.0
 */
public class TranslateComplexPlane implements IComplexPlane {

    /**
     * The decorated complex plane.
     */
    private final IComplexPlane plane;

    /**
     * The complex number added to each complex number (the new center of the image).
     */
    private final IComplex offset;

    /**
     * Creates a new TranslateComplexPlane.
     *
     * @param plane The complex plane to decorate.
     * @param offset The new center of the image.
     */
    public TranslateComplexPlane(IComplexPlane plane, IComplex offset) {
        this.plane = plane;
        this.offset = offset;
    }

    /**
     * Gives the complex number associated to a pixel, translated by the offset.
     *
     * @param row The row of the pixel.
     * @param column The column of the pixel.
     *
     * @return The complex number associated to the pixel.
     */
    @Override
    public IComplex asComplex(int row, int column) {
        IComplex original = plane.asComplex(row, column);
        return original.add(offset);
    }
}