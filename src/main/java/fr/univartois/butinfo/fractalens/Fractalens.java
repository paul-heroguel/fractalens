package fr.univartois.butinfo.fractalens;

import java.awt.Color;

import fr.univartois.butinfo.fractalens.color.GrayscaleColorPalette;
import fr.univartois.butinfo.fractalens.color.GradientColorPalette;
import fr.univartois.butinfo.fractalens.color.IColorPalette;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.ComplexPlane;
import fr.univartois.butinfo.fractalens.complex.IComplexPlane;
import fr.univartois.butinfo.fractalens.complex.ScaleComplexPlane;
import fr.univartois.butinfo.fractalens.complex.TranslateComplexPlane;
import fr.univartois.butinfo.fractalens.complex.sequence.BurningShipSequence;
import fr.univartois.butinfo.fractalens.complex.sequence.GenericComplexSequence;
import fr.univartois.butinfo.fractalens.complex.sequence.MandelbrotSequence;
import fr.univartois.butinfo.fractalens.generator.FractalGenerator;

public class Fractalens {

    public static void main(String[] args) {
        generateMandelbrot();
        generateBurningShip();
        generateLambdaFractal();

        System.out.println("Les trois fractales ont été générées.");
    }

    private static void generateMandelbrot() {
        int width = 800;
        int height = 600;
        int iterations = 250;

        IComplexPlane plane = new ComplexPlane(width, height);
        plane = new ScaleComplexPlane(plane, 0.004);
        plane = new TranslateComplexPlane(
                plane, new Complex(-0.75, 0)
        );

        IColorPalette palette = new GrayscaleColorPalette();

        FractalGenerator generator = new FractalGenerator(
                width,
                height,
                plane,
                (initial, max) -> new MandelbrotSequence(initial, max),
                iterations,
                palette,
                "mandelbrot.png"
        );

        generator.generateImage();
        generator.saveImage();
        System.out.println("Image générée : mandelbrot.png");
    }

    private static void generateBurningShip() {
        int width = 800;
        int height = 800;
        int iterations = 64;

        IComplexPlane plane = new ComplexPlane(width, height);
        plane = new ScaleComplexPlane(plane, 0.0001);
        plane = new TranslateComplexPlane(
                plane, new Complex(-1.755, -0.03)
        );

        IColorPalette palette = new GradientColorPalette(
                new Color(255, 220, 100),
                new Color(100, 20, 120)
        );

        FractalGenerator generator = new FractalGenerator(
                width,
                height,
                plane,
                (initial, max) ->
                        new BurningShipSequence(initial, initial, max),
                iterations,
                palette,
                "burning-ship.png"
        );

        generator.generateImage();
        generator.saveImage();
        System.out.println("Image générée : burning-ship.png");

    }

    private static void generateLambdaFractal() {
        int width = 800;
        int height = 800;
        int iterations = 150;

        IComplexPlane plane = new ComplexPlane(width, height);
        plane = new ScaleComplexPlane(plane, 0.0035);
        plane = new TranslateComplexPlane(
                plane, new Complex(0, 0)
        );

        // Constante de la suite cubique : z(n+1) = z(n)^3 + c
        Complex constant = new Complex(-0.5, 0.55);

        IColorPalette palette = new GradientColorPalette(
                new Color(20, 20, 80),
                new Color(255, 100, 180)
        );

        FractalGenerator generator = new FractalGenerator(
                width,
                height,
                plane,
                (initial, max) -> new GenericComplexSequence(
                        initial,
                        (previous, first) -> previous.multiply(previous).multiply(previous).add(constant),
                        max
                ),
                iterations,
                palette,
                "fractal-lambda.png"
        );

        generator.generateImage();
        generator.saveImage();
        System.out.println("Image générée : fractal-lambda.png");
    }
}