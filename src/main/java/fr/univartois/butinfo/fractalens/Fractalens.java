package fr.univartois.butinfo.fractalens;

import java.util.concurrent.Callable;

import fr.univartois.butinfo.fractalens.color.ColorPalette;
import fr.univartois.butinfo.fractalens.complex.Complex;
import fr.univartois.butinfo.fractalens.complex.sequence.ComplexSequenceType;
import fr.univartois.butinfo.fractalens.generator.AnimatedFractalGenerator;
import fr.univartois.butinfo.fractalens.generator.FractalGenerator;
import fr.univartois.butinfo.fractalens.generator.FractalGeneratorBuilder;
import fr.univartois.butinfo.fractalens.generator.RotationAnimationGeneratorFactory;
import fr.univartois.butinfo.fractalens.generator.ZoomAnimationGeneratorFactory;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

/**
 * The Fractalens class is the main class of the application: it reads the options given
 * on the command line, configures the fractal generator with its builder, and generates
 * the image or the animation of the fractal.
 *
 * @author Aya Khemmou
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
@Command(name = "fractalens", sortOptions = false,
        description = "Generates an image or an animation of a fractal.")
public class Fractalens implements Callable<Integer> {

    /**
     * The factor by which the scale is multiplied between two images of a zoom.
     */
    private static final double ZOOM_FACTOR = 0.95;

    /**
     * The real part of the initial constant c used for the rotation.
     */
    private static final double ROTATION_CONSTANT = 0.7885;

    /**
     * The name of the fractal to generate.
     */
    @Option(names = {"-f", "--fractal-name"}, paramLabel = "<name>",
            description = "The name of the fractal to generate (${COMPLETION-CANDIDATES}). "
                    + "Default: ${DEFAULT-VALUE}.")
    private ComplexSequenceType fractalName = ComplexSequenceType.JULIA;

    /**
     * The height of the image, in pixels.
     */
    @Option(names = {"-h", "--height"}, paramLabel = "<pixels>",
            description = "The height of the image, in pixels. Default: ${DEFAULT-VALUE}.")
    private int height = 600;

    /**
     * The width of the image, in pixels.
     */
    @Option(names = {"-w", "--width"}, paramLabel = "<pixels>",
            description = "The width of the image, in pixels. Default: ${DEFAULT-VALUE}.")
    private int width = 800;

    /**
     * The scale to apply on the image.
     */
    @Option(names = {"-s", "--scale"}, paramLabel = "<zoom>",
            description = "The scale to apply on the image. Default: ${DEFAULT-VALUE}.")
    private double scale = 0.004;

    /**
     * The real part of the center of the image.
     */
    @Option(names = {"-x", "--focus-x"}, paramLabel = "<number>",
            description = "The real part of the center of the image. Default: ${DEFAULT-VALUE}.")
    private double focusX = 0;

    /**
     * The imaginary part of the center of the image.
     */
    @Option(names = {"-y", "--focus-y"}, paramLabel = "<number>",
            description = "The imaginary part of the center of the image. "
                    + "Default: ${DEFAULT-VALUE}.")
    private double focusY = 0;

    /**
     * The maximum number of iterations used to generate the fractal.
     */
    @Option(names = {"-n", "--nb-iterations"}, paramLabel = "<number>",
            description = "The maximum number of iterations used to generate the fractal. "
                    + "Default: ${DEFAULT-VALUE}.")
    private int nbIterations = 100;

    /**
     * The name of the color palette to use.
     */
    @Option(names = {"-p", "--palette-name"}, paramLabel = "<name>",
            description = "The name of the color palette to use (${COMPLETION-CANDIDATES}). "
                    + "Default: ${DEFAULT-VALUE}.")
    private ColorPalette paletteName = ColorPalette.GRAYSCALE;

    /**
     * The type of image to generate.
     */
    @Option(names = {"-t", "--type"}, paramLabel = "<type>",
            description = "The type of image to generate (${COMPLETION-CANDIDATES}). "
                    + "Default: ${DEFAULT-VALUE}.")
    private ImageType type = ImageType.IMAGE;

    /**
     * The number of images to generate for the animations.
     */
    @Option(names = {"-i", "--image-count"}, paramLabel = "<number>",
            description = "The number of images to generate for the animations. "
                    + "Default: ${DEFAULT-VALUE}.")
    private int imageCount = 30;

    /**
     * The name of the file in which the fractal is saved.
     */
    @Option(names = {"-o", "--output"}, paramLabel = "<file>",
            description = "The name of the file in which the fractal is saved. "
                    + "Default: ${DEFAULT-VALUE}.")
    private String output = "fractal.png";

    /**
     * Whether the help message has been asked.
     * Only {@code --help} is used, because {@code -h} is the option for the height.
     */
    @Option(names = "--help", usageHelp = true, description = "Shows this help message.")
    private boolean help;

    /**
     * Creates a new Fractalens command, with the default values of the options.
     */
    public Fractalens() {
        // the default values are given on the fields
    }

    /**
     * Runs the application with the options given on the command line.
     * If no option is given, the help message is displayed.
     *
     * @param args The command-line arguments.
     */
    public static void main(String[] args) {
        CommandLine commandLine = createCommandLine();

        if (args.length == 0) {
            commandLine.usage(System.out);
            return;
        }

        System.exit(commandLine.execute(args));
    }

    /**
     * Creates the object reading the command line of the application.
     *
     * @return The object reading the command line.
     */
    static CommandLine createCommandLine() {
        CommandLine commandLine = new CommandLine(new Fractalens());
        // the names of the enumerations can be written in lower case
        commandLine.setCaseInsensitiveEnumValuesAllowed(true);
        return commandLine;
    }

    /*
     * (non-Javadoc)
     *
     * @see java.util.concurrent.Callable#call()
     */
    @Override
    public Integer call() {
        // the generator is configured with the builder, from the options
        FractalGeneratorBuilder builder = new FractalGeneratorBuilder()
                .setSize(width, height)
                .setZoom(scale)
                .setCenter(new Complex(focusX, focusY))
                .setMaxIterations(nbIterations)
                .setSequence(fractalName)
                .setPalette(paletteName)
                .setOutputPath(output);

        switch (type) {
            case IMAGE -> generateImage(builder);
            case ZOOM -> generateZoom(builder);
            case ROTATION -> generateRotation(builder);
        }

        System.out.println("Fractal saved in " + output);
        return 0;
    }

    /**
     * Generates a single image of the fractal.
     *
     * @param builder The builder configured with the options.
     */
    private void generateImage(FractalGeneratorBuilder builder) {
        FractalGenerator generator = builder.build();
        generator.generateImage();
        generator.saveImage();
    }

    /**
     * Generates an animation zooming progressively on the center of the image.
     *
     * @param builder The builder configured with the options.
     */
    private void generateZoom(FractalGeneratorBuilder builder) {
        AnimatedFractalGenerator animation = ZoomAnimationGeneratorFactory.createZoomAnimation(
                builder, scale, ZOOM_FACTOR, imageCount);
        animation.setOutputPath(output);
        animation.saveImage();
    }

    /**
     * Generates an animation applying a full rotation on the constant of the Julia
     * sequence, starting from c = 0.7885 + 0i.
     *
     * @param builder The builder configured with the options.
     */
    private void generateRotation(FractalGeneratorBuilder builder) {
        double angleStep = (2 * Math.PI) / imageCount;
        AnimatedFractalGenerator animation =
                RotationAnimationGeneratorFactory.createRotationAnimation(
                        builder, new Complex(ROTATION_CONSTANT, 0), angleStep, imageCount);
        animation.setOutputPath(output);
        animation.saveImage();
    }

}
