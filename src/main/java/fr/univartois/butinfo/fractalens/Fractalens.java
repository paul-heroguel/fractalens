package fr.univartois.butinfo.fractalens;

import java.awt.Color;

import fr.univartois.butinfo.fractalens.color.ColorPalette;
import fr.univartois.butinfo.fractalens.color.GradientColorPalette;
import fr.univartois.butinfo.fractalens.color.IColorPalette;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.sequence.BurningShipSequence;
import fr.univartois.butinfo.fractalens.complex.sequence.GenericComplexSequence;
import fr.univartois.butinfo.fractalens.complex.sequence.MandelbrotSequence;
import fr.univartois.butinfo.fractalens.generator.FractalGenerator;
import fr.univartois.butinfo.fractalens.generator.FractalGeneratorBuilder;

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

        FractalGenerator generator = new FractalGeneratorBuilder()
                .setSize(width, height)
                .setMaxIterations(iterations)
                .setZoom(0.004)
                .setCenter(new Complex(-0.75, 0))
                .setSequence((initial, max) ->
                        new MandelbrotSequence(initial, max))
                .setPalette(ColorPalette.GRAYSCALE)
                .setOutputPath("mandelbrot.png")
                .build();

        generator.generateImage();
        generator.saveImage();

        System.out.println("Image générée : mandelbrot.png");
    }

    private static void generateBurningShip() {
        int width = 800;
        int height = 800;
        int iterations = 64;

        IColorPalette palette = new GradientColorPalette(
                new Color(255, 220, 100),
                new Color(100, 20, 120));

        FractalGenerator generator = new FractalGeneratorBuilder()
                .setSize(width, height)
                .setMaxIterations(iterations)
                .setZoom(0.0001)
                .setCenter(new Complex(-1.755, -0.03))
                .setSequence((initial, max) ->
                        new BurningShipSequence(initial, initial, max))
                .setPalette(palette)
                .setOutputPath("burning-ship.png")
                .build();

        generator.generateImage();
        generator.saveImage();

        System.out.println("Image générée : burning-ship.png");
    }

    private static void generateLambdaFractal() {
        int width = 800;
        int height = 800;
        int iterations = 150;

        Complex constant = new Complex(-0.5, 0.55);

        IColorPalette palette = new GradientColorPalette(
                new Color(20, 20, 80),
                new Color(255, 100, 180));

        FractalGenerator generator = new FractalGeneratorBuilder()
                .setSize(width, height)
                .setMaxIterations(iterations)
                .setZoom(0.0035)
                .setCenter(new Complex(0, 0))
                .setSequence((initial, max) ->
                        new GenericComplexSequence(
                                initial,
                                (previous, first) -> previous
                                        .multiply(previous)
                                        .multiply(previous)
                                        .add(constant),
                                max))
                .setPalette(palette)
                .setOutputPath("fractal-lambda.png")
                .build();

        generator.generateImage();
        generator.saveImage();

        System.out.println("Image générée : fractal-lambda.png");
    }
}