package fr.univartois.butinfo.fractalens;

import java.awt.Color;

import fr.univartois.butinfo.fractalens.color.ColorPalette;
import fr.univartois.butinfo.fractalens.color.GradientColorPalette;
import fr.univartois.butinfo.fractalens.color.GrayscaleColorPalette;
import fr.univartois.butinfo.fractalens.color.IColorPalette;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.ComplexPlane;
import fr.univartois.butinfo.fractalens.complex.IComplex;
import fr.univartois.butinfo.fractalens.complex.IComplexPlane;
import fr.univartois.butinfo.fractalens.complex.ScaleComplexPlane;
import fr.univartois.butinfo.fractalens.complex.TranslateComplexPlane;
import fr.univartois.butinfo.fractalens.complex.sequence.BurningShipSequence;
import fr.univartois.butinfo.fractalens.complex.sequence.ComplexSequenceType;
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
        int width = 600;
        int height = 800;
        int iterations = 250;

        IComplexPlane plane = new ComplexPlane(width, height);
        plane = new ScaleComplexPlane(plane, 0.001);
        plane = new TranslateComplexPlane(
                plane, new Complex(-0.75, 0)
        );

        IColorPalette palette = new GrayscaleColorPalette();

        FractalGenerator generator = new FractalGeneratorBuilder()
                .setSize(width, height)
                .setZoom(0.001)
                .setCenter(new Complex(-0.75, 0))
                .setMaxIterations(iterations)
                .setSequence(ComplexSequenceType.MANDELBROT.getSequenceFactory())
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
                new Color(100, 20, 120)
        );

        FractalGenerator generator = new FractalGeneratorBuilder()
                .setSize(width, height)
                .setZoom(0.0001)
                .setCenter(new Complex(-1.755, -0.03))
                .setMaxIterations(iterations)
                .setSequence(ComplexSequenceType.BURNING_SHIP.getSequenceFactory())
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

        IComplexPlane plane = new ComplexPlane(width, height);
        plane = new ScaleComplexPlane(plane, 0.003);
        plane = new TranslateComplexPlane(
                plane, new Complex(-0.2, 0)
        );

        IColorPalette palette = new GradientColorPalette(
                new Color(20, 20, 80),
                new Color(255, 100, 180)
        );

        FractalGenerator generator = new FractalGeneratorBuilder()
                .setSize(width, height)
                .setZoom(0.003)
                .setCenter(new Complex(-0.2, 0))
                .setMaxIterations(iterations)
                .setSequence((initial, max) -> new GenericComplexSequence(
                        initial,
                        (previous, first) ->
                                previous.power(2).add(first),
                        max
                ))
                .setPalette(palette)
                .setOutputPath("fractal-lambda.png")
                .build();

        generator.generateImage();
        generator.saveImage();
        System.out.println("Image générée : fractal-lambda.png");
    }
}