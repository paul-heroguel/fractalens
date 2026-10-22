package fr.univartois.butinfo.fractalens;

import java.awt.Color;

import fr.univartois.butinfo.fractalens.color.ColorPalette;
import fr.univartois.butinfo.fractalens.color.GradientColorPalette;
import fr.univartois.butinfo.fractalens.color.IColorPalette;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.sequence.ComplexSequenceType;
import fr.univartois.butinfo.fractalens.complex.sequence.GenericComplexSequence;
import fr.univartois.butinfo.fractalens.generator.AnimatedFractalGenerator;
import fr.univartois.butinfo.fractalens.generator.FractalGenerator;
import fr.univartois.butinfo.fractalens.generator.FractalGeneratorBuilder;
import fr.univartois.butinfo.fractalens.generator.RotationAnimationGeneratorFactory;
import fr.univartois.butinfo.fractalens.generator.ZoomAnimationGeneratorFactory;

public class Fractalens {

    public static void main(String[] args) {
        // Images statiques
        generateMandelbrot();
        generateBurningShip();
        generateLambdaFractal();

        // Animations GIF
        generateMandelbrotZoomGif();
        generateJuliaRotationGif();

        System.out.println("\nToutes les images et animations ont été générées avec succès.");
    }

    private static void generateMandelbrot() {
        int width = 800;
        int height = 800;
        int iterations = 250;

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
                        (previous, first) -> previous.power(2).add(first),
                        max
                ))
                .setPalette(palette)
                .setOutputPath("fractal-lambda.png")
                .build();

        generator.generateImage();
        generator.saveImage();
        System.out.println("Image générée : fractal-lambda.png");
    }

    private static void generateMandelbrotZoomGif() {
        // Point de centrage pour le zoom Mandelbrot demandé dans le sujet du Sprint 6
        Complex center = new Complex(-0.743643887037151, 0.131825904205330);

        FractalGeneratorBuilder builder = new FractalGeneratorBuilder();
        builder.setSize(800, 600);
        builder.setMaxIterations(150);
        builder.setSequence(ComplexSequenceType.MANDELBROT.getSequenceFactory());
        builder.setPalette(ColorPalette.GRAYSCALE);
        builder.setCenter(center);

        AnimatedFractalGenerator animatedGen = ZoomAnimationGeneratorFactory.createZoomAnimation(
                builder,
                0.005,  // Zoom initial
                0.85,   // Facteur de zoom
                30      // Nombre d'images
        );

        animatedGen.setOutputPath("mandelbrot_zoom.gif");
        animatedGen.saveImage();
        System.out.println("Animation GIF générée : mandelbrot_zoom.gif");
    }

    private static void generateJuliaRotationGif() {
        FractalGeneratorBuilder builder = new FractalGeneratorBuilder();
        builder.setSize(800, 600);
        builder.setMaxIterations(150);
        builder.setCenter(new Complex(0, 0));
        builder.setZoom(0.004);
        builder.setPalette(ColorPalette.GRAYSCALE);
        builder.setSequence(ComplexSequenceType.JULIA.getSequenceFactory());

        int frameCount = 36;
        double angleStep = (2 * Math.PI) / frameCount;

        AnimatedFractalGenerator animatedGen = RotationAnimationGeneratorFactory.createRotationAnimation(
                builder,
                new Complex(0.7885, 0), // Constant c initiale pour Julia
                angleStep,
                frameCount
        );

        animatedGen.setOutputPath("julia_rotation.gif");
        animatedGen.saveImage();
        System.out.println("Animation GIF générée : julia_rotation.gif");
    }
}