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
 * Generates an animated GIF from several fractal generators.
 */
public class AnimatedGifGenerator implements IFractalGenerator {

    private final List<IFractalGenerator> generators;
    private final String outputPath;
    private final int delay;
    private final boolean loop;

    private IFractalImage image;

    /**
     * Creates an animated GIF generator.
     *
     * @param generators generators used to create the frames
     * @param outputPath destination path of the GIF
     * @param delay delay between frames in hundredths of a second
     * @param loop whether the animation loops indefinitely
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
     * Generates the first frame.
     *
     * @return the first generated image
     */
    @Override
    public IFractalImage generateImage() {
        image = generators.get(0).generateImage();
        return image;
    }

    /**
     * Computes the color of a pixel using the first generator.
     *
     * @param row pixel row
     * @param column pixel column
     * @return computed pixel color
     */
    @Override
    public Color computePixelColor(int row, int column) {
        return generators.get(0).computePixelColor(row, column);
    }

    /**
     * Generates all frames and saves them as an animated GIF.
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