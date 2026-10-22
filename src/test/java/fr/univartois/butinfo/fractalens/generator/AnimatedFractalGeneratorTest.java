package fr.univartois.butinfo.fractalens.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import fr.univartois.butinfo.fractalens.color.ColorPalette;
import fr.univartois.butinfo.fractalens.complex.sequence.ComplexSequenceType;

class AnimatedFractalGeneratorTest {

    private FractalGeneratorBuilder builder;

    @BeforeEach//avant chaque test
    void setUp() {//pour ne pas avoir d'erreur
        builder = new FractalGeneratorBuilder()//Instancie et un FractalGeneratorBuilder valide
                .setSequence(ComplexSequenceType.MANDELBROT)//fourni une suite complexe
                .setPalette(ColorPalette.GRAYSCALE);//fourni une palette
    }

    @Test
    void testCompositeStructure() {
        AnimatedFractalGenerator composite = new AnimatedFractalGenerator();//instancie objet et composite a tester
        assertEquals(0, composite.getGenerators().size());//verifie composite = 0
        composite.addGenerator(builder.build());//genere fractal via builder
        assertEquals(1, composite.getGenerators().size());//verifie que liste = 1
        assertNotNull(composite.getGenerators().get(0));//verfie que element pas nul
    }

    @Test
    void testZoomAnimationFactory() {
        AnimatedFractalGenerator animation = ZoomAnimationGeneratorFactory.createZoomAnimation(builder, 0.004, 0.9, 5);
        assertEquals(5, animation.getGenerators().size());//verifie que les generateur ont ete crées
    }
}