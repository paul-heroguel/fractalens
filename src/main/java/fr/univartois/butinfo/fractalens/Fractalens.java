package fr.univartois.butinfo.fractalens;

import fr.univartois.butinfo.fractalens.color.GrayscaleColorPalette;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.ComplexPlane;
import fr.univartois.butinfo.fractalens.complex.IComplexPlane;
import fr.univartois.butinfo.fractalens.complex.ScaleComplexPlane;
import fr.univartois.butinfo.fractalens.complex.sequence.JuliaSequence;
import fr.univartois.butinfo.fractalens.generator.FractalGenerator;

import java.util.Scanner;

public class Fractalens {

    private static final int WIDTH = 600;
    private static final int HEIGHT = 800;
    private static final int MAX_ITERATIONS = 100;
    private static final double ZOOM = 0.004;

    public static void main(String[] args) {

        // Constante de Julia
        Complex juliaConstant = new Complex(-0.4, 0.6);

        // Création du plan complexe avec le zoom
        IComplexPlane plane = new ComplexPlane(WIDTH, HEIGHT);
        IComplexPlane zoomedPlane = new ScaleComplexPlane(plane, ZOOM);

        // Création de la palette en niveaux de gris
        GrayscaleColorPalette palette = new GrayscaleColorPalette();

        // Demande du nom du fichier de sortie
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nom du fichier de sortie (ex : julia.png) : ");
        String outputPath = scanner.nextLine();
        scanner.close();

        // Création du générateur de fractale
        FractalGenerator generator = new FractalGenerator(
                WIDTH,
                HEIGHT,
                zoomedPlane,
                (initialComplex, maxIterations) ->
                        new JuliaSequence(initialComplex, juliaConstant, maxIterations),
                MAX_ITERATIONS,
                palette,
                outputPath
        );

        // Génération et sauvegarde de l'image
        generator.generateImage();
        generator.saveImage();

        System.out.println("Fractale générée : " + outputPath);
    }
}