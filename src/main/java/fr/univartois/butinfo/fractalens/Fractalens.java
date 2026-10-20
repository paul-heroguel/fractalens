package fr.univartois.butinfo.fractalens;

import java.awt.Color;
import java.util.Scanner;

import fr.univartois.butinfo.fractalens.color.FixedColorPalette;
import fr.univartois.butinfo.fractalens.color.GradientColorPalette;
import fr.univartois.butinfo.fractalens.color.IColorPalette;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.ComplexPlane;
import fr.univartois.butinfo.fractalens.complex.IComplexPlane;
import fr.univartois.butinfo.fractalens.complex.ScaleComplexPlane;
import fr.univartois.butinfo.fractalens.complex.TranslateComplexPlane;
import fr.univartois.butinfo.fractalens.complex.sequence.JuliaSequence;
import fr.univartois.butinfo.fractalens.generator.FractalGenerator;

public class Fractalens {

    private static final int WIDTH = 600;
    private static final int HEIGHT = 800;
    private static final int MAX_ITERATIONS = 100;
    private static final double ZOOM = 0.004;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Plan complexe avec zoom
        IComplexPlane plane = new ComplexPlane(WIDTH, HEIGHT);
        plane = new ScaleComplexPlane(plane, ZOOM);

        // Première image
        generateFractal(
                plane,
                new Complex(-0.4, 0.6),
                new Complex(0.1, 0.6),
                new FixedColorPalette(),
                "julia1.png"
        );

        // Deuxième image
        IColorPalette palette = new GradientColorPalette(
                Color.YELLOW,
                Color.RED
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