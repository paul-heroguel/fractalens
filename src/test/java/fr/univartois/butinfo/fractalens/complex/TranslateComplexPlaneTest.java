package fr.univartois.butinfo.fractalens.complex;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Test class for {@link TranslateComplexPlane}.
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
class TranslateComplexPlaneTest {

    @Test
    void testAsComplexWithTranslation() {
        IComplexPlane basePlane = new ComplexPlane(800, 600);
        IComplex offset = new Complex(0.1, 0.6);
        IComplexPlane translatedPlane = new TranslateComplexPlane(basePlane, offset);

        IComplex center = translatedPlane.asComplex(300, 400);
        IComplex expectedCenter = new Complex(0.1, 0.6);
        assertEquals(expectedCenter, center);

        IComplex topLeft = translatedPlane.asComplex(0, 0);
        IComplex expectedTopLeft = new Complex(-399.9, 300.6);
        assertEquals(expectedTopLeft, topLeft);
    }
}