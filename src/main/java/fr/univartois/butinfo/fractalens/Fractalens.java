package fr.univartois.butinfo.fractalens;

import java.awt.Color;
import java.util.Scanner;

import fr.univartois.butinfo.fractalens.color.GradientColorPalette;
import fr.univartois.butinfo.fractalens.color.GrayscaleColorPalette;
import fr.univartois.butinfo.fractalens.color.IColorPalette;
import fr.univartois.butinfo.fractalens.color.InvertedColorPaletteDecorator;
import fr.univartois.butinfo.fractalens.color.MaskColorPalette;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.ComplexPlane;
import fr.univartois.butinfo.fractalens.complex.IComplexPlane;
import fr.univartois.butinfo.fractalens.complex.ScaleComplexPlane;
import fr.univartois.butinfo.fractalens.complex.TranslateComplexPlane;
import fr.univartois.butinfo.fractalens.complex.sequence.JuliaSequence;
import fr.univartois.butinfo.fractalens.generator.FractalGenerator;

public class Fractalens {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 800;
    private static final int MAX_ITERATIONS = 250;
    private static final double ZOOM = 0.001;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Plan complexe avec zoom
        IComplexPlane plane = new ComplexPlane(WIDTH, HEIGHT);
        plane = new ScaleComplexPlane(plane, ZOOM);

        // Première image : dégradé cyan -> bleu
        IColorPalette gradientPalette = new GradientColorPalette(
                new Color(0, 255, 255),
                new Color(0, 0, 180)
        );

        generateFractal(
                plane,
                new Complex(-0.4, 0.6),
                new Complex(0.1, 0.6),
                gradientPalette,
                "julia1.png"
        );

        // Deuxième image : niveaux de gris inversés, avec un masque jaune (rouge + vert)
        IColorPalette palette = new MaskColorPalette(
                new InvertedColorPaletteDecorator(new GrayscaleColorPalette()),
                true,
                true,
                false
        );

        generateFractal(
                plane,
                new Complex(0.285, 0.01),
                new Complex(-0.47, -0.21),
                palette,
                "julia2.png"
        );

        scanner.close();

        System.out.println("Les deux fractales ont été générées.");
    }

    private static void generateFractal(
            IComplexPlane plane,
            Complex juliaConstant,
            Complex center,
            IColorPalette palette,
            String outputPath) {

        // Translation du plan après le zoom
        IComplexPlane translatedPlane =
                new TranslateComplexPlane(plane, center);

        FractalGenerator generator = new FractalGenerator(
                WIDTH,
                HEIGHT,
                translatedPlane,
                (initialComplex, maxIterations) ->
                        new JuliaSequence(
                                initialComplex,
                                juliaConstant,
                                maxIterations
                        ),
                MAX_ITERATIONS,
                palette,
                outputPath
        );

        generator.generateImage();
        generator.saveImage();

        System.out.println("Fractale générée : " + outputPath);
    }
}