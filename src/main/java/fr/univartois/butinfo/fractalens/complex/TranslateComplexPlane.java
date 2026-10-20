package fr.univartois.butinfo.fractalens.complex;

/**
 * Decorator for {@link IComplexPlane} that applies a translation to the complex plane.
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
public class TranslateComplexPlane implements IComplexPlane {

    /**
     * The underlying complex plane.
     */
    private final IComplexPlane plane;

    /**
     * The offset complex number to shift the plane's center.
     */
    private final IComplex offset;

    /**
     * Constructs a new TranslateComplexPlane decorator.
     *
     * @param plane The complex plane to decorate.
     * @param offset The complex number representing the translation offset.
     */
    public TranslateComplexPlane(IComplexPlane plane, IComplex offset) {
        this.plane = plane;
        this.offset = offset;
    }

    @Override
    public IComplex asComplex(int row, int column) {
        IComplex original = plane.asComplex(row, column);
        return original.add(offset);
    }
}