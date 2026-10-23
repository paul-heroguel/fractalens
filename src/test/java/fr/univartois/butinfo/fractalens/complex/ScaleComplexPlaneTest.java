package fr.univartois.butinfo.fractalens.complex;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Test class for {@link ScaleComplexPlane}.
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
class ScaleComplexPlaneTest {

    @Test
    void testAsComplexWithZoom() {
        // default plane of size 800x600
        IComplexPlane basePlane = new ComplexPlane(800, 600);

        // zoom decorator with a scale of 0.004
        double scale = 0.004;
        IComplexPlane scaledPlane = new ScaleComplexPlane(basePlane, scale);

        // pixel at the center (300, 400) -> must give 0 + 0i
        IComplex center = scaledPlane.asComplex(300, 400);
        IComplex expectedCenter = new Complex(0.0, 0.0);
        assertEquals(expectedCenter, center);

        // pixel (0, 0) in the default plane = (-400, 300)
        // with the scale 0.004 -> (-400 * 0.004, 300 * 0.004) = (-1.6, 1.2)
        IComplex topLeft = scaledPlane.asComplex(0, 0);
        IComplex expectedTopLeft = new Complex(-1.6, 1.2);
        assertEquals(expectedTopLeft, topLeft);
    }
}