package fr.univartois.butinfo.fractalens.generator;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageOutputStream;

import fr.univartois.butinfo.fractalens.image.BufferedImageAdapter;
import fr.univartois.butinfo.fractalens.image.IFractalImage;

/**
 * The AnimatedGifGenerator class generates an animated GIF from several fractal
 * generators: each generator gives one image of the animation.
 *
 * @author Aya Khemmou
 *
 * @version 0.1.0
 */
public class AnimatedGifGenerator implements IFractalGenerator {

    /**
     * The generators giving the images of the animation.
     */
    private final List<IFractalGenerator> generators;
    /**
     * The path of the GIF file.
     */
    private final String outputPath;
    /**
     * The delay between two images, in hundredths of a second.
     */
    private final int delay;
    /**
     * Whether the animation loops.
     */
    private final boolean loop;

    /**
     * The last generated image.
     */
    private IFractalImage image;

    /**
     * Creates an animated GIF generator.
     *
     * @param generators The generators giving the images of the animation.
     * @param outputPath The path of the GIF file.
     * @param delay The delay between two images, in hundredths of a second.
     * @param loop Whether the animation loops.
     *
     * @throws IllegalArgumentException If a parameter is invalid.
     */
    public AnimatedGifGenerator(
            List<IFractalGenerator> generators,
            String outputPath,
            int delay,
            boolean loop) {

        if (generators == null || generators.isEmpty()) {
            throw new IllegalArgumentException(
                    "The generator list must not be null or empty.");
        }

        for (IFractalGenerator generator : generators) {
            if (generator == null) {
                throw new IllegalArgumentException(
                        "The generator list must not contain null.");
            }
        }

        if (outputPath == null || outputPath.isBlank()) {
            throw new IllegalArgumentException(
                    "The output path must not be empty.");
        }

        if (delay < 0) {
            throw new IllegalArgumentException(
                    "The delay must not be negative.");
        }

        this.generators = List.copyOf(generators);
        this.outputPath = outputPath;
        this.delay = delay;
        this.loop = loop;
    }

    /**
     * Generates the first image of the animation.
     *
     * @return The first generated image.
     */
    @Override
    public IFractalImage generateImage() {
        image = generators.get(0).generateImage();
        return image;
    }

    /**
     * Computes the color of a pixel using the first generator.
     *
     * @param row The row of the pixel.
     * @param column The column of the pixel.
     *
     * @return The color of the pixel.
     */
    @Override
    public Color computePixelColor(int row, int column) {
        return generators.get(0).computePixelColor(row, column);
    }

    /**
     * Generates all the images and saves them in the animated GIF file.
     *
     * @throws IllegalStateException If the GIF file cannot be written.
     */
    @Override
    public void saveImage() {
        List<BufferedImage> frames = generators.stream()
                .map(IFractalGenerator::generateImage)
                .map(frame -> {
                    if (!(frame instanceof BufferedImageAdapter adapter)) {
                        throw new IllegalStateException(
                                "Frames must use BufferedImageAdapter.");
                    }
                    return adapter.getBufferedImage();
                })
                .toList();

        try {
            writeGif(frames);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Unable to save the animated GIF: " + outputPath, e);
        }
    }

    /**
     * Writes the images in the GIF file.
     *
     * @param frames The images of the animation.
     *
     * @throws IOException If an I/O error occurs while writing the file.
     */
    private void writeGif(List<BufferedImage> frames) throws IOException {
        var writers = ImageIO.getImageWritersBySuffix("gif");

        if (!writers.hasNext()) {
            throw new IOException("No GIF writer is available.");
        }

        ImageWriter writer = writers.next();

        try (ImageOutputStream output = ImageIO.createImageOutputStream(
                Path.of(outputPath).toFile())) {

            if (output == null) {
                throw new IOException("Unable to create the output stream.");
            }

            writer.setOutput(output);
            writer.prepareWriteSequence(null);

            for (int i = 0; i < frames.size(); i++) {
                BufferedImage frame = frames.get(i);

                ImageTypeSpecifier type =
                        ImageTypeSpecifier.createFromRenderedImage(frame);

                IIOMetadata metadata = writer.getDefaultImageMetadata(
                        type, writer.getDefaultWriteParam());

                configureMetadata(metadata, i == 0);

                writer.writeToSequence(
                        new IIOImage(frame, null, metadata),
                        writer.getDefaultWriteParam());
            }

            writer.endWriteSequence();
        } finally {
            writer.dispose();
        }
    }

    /**
     * Sets the metadata of an image of the GIF (delay, and loop for the first image).
     *
     * @param metadata The metadata to configure.
     * @param firstFrame Whether the image is the first one of the animation.
     *
     * @throws IOException If the metadata cannot be updated.
     */
    private void configureMetadata(
            IIOMetadata metadata,
            boolean firstFrame) throws IOException {

        String format = metadata.getNativeMetadataFormatName();

        IIOMetadataNode root =
                (IIOMetadataNode) metadata.getAsTree(format);

        IIOMetadataNode control =
                getNode(root, "GraphicControlExtension");

        control.setAttribute("disposalMethod", "none");
        control.setAttribute("userInputFlag", "FALSE");
        control.setAttribute("transparentColorFlag", "FALSE");
        control.setAttribute("delayTime", Integer.toString(delay));
        control.setAttribute("transparentColorIndex", "0");

        if (firstFrame && loop) {
            IIOMetadataNode extensions =
                    getNode(root, "ApplicationExtensions");

            IIOMetadataNode extension =
                    new IIOMetadataNode("ApplicationExtension");

            extension.setAttribute("applicationID", "NETSCAPE");
            extension.setAttribute("authenticationCode", "2.0");
            extension.setUserObject(new byte[] { 1, 0, 0 });

            extensions.appendChild(extension);
        }

        metadata.setFromTree(format, root);
    }

    /**
     * Gives the child node with the given name, and creates it if it does not exist.
     *
     * @param root The parent node.
     * @param name The name of the child node.
     *
     * @return The child node with the given name.
     */
    private IIOMetadataNode getNode(
            IIOMetadataNode root,
            String name) {

        for (int i = 0; i < root.getLength(); i++) {
            if (root.item(i).getNodeName().equals(name)) {
                return (IIOMetadataNode) root.item(i);
            }
        }

        IIOMetadataNode node = new IIOMetadataNode(name);
        root.appendChild(node);
        return node;
    }
}