package fr.univartois.butinfo.fractalens.image;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * The BufferedImageAdapter class adapts a {@link BufferedImage}, so that it can be used as
 * an {@link IFractalImage} (Adapter design pattern).
 *
 * @author Adam Bierent
 *
 * @version 0.1.0
 */
public class BufferedImageAdapter implements IFractalImage {

    /**
     * The adapted image.
     */
    private final BufferedImage image;

    /**
     * Creates a new BufferedImageAdapter.
     *
     * @param image The image to adapt.
     */
    public BufferedImageAdapter(BufferedImage image) {
        this.image = image;
    }

    /**
     * Gives the height of this image, measured in pixels.
     *
     * @return The height of this image.
     */
    @Override
    public int getHeight() {
        return image.getHeight();
    }

    /**
     * Gives the width of this image, measured in pixels.
     *
     * @return The width of this image.
     */
    @Override
    public int getWidth() {
        return image.getWidth();
    }

    /**
     * Updates the color of a pixel.
     * The coordinates are swapped, because a BufferedImage uses (x, y) = (column, row).
     *
     * @param row The row of the pixel.
     * @param column The column of the pixel.
     * @param color The new color of the pixel.
     */
    @Override
    public void setColor(int row, int column, Color color) {
        image.setRGB(column, row, color.getRGB());
    }

    /**
     * Saves this image in a PNG file.
     *
     * @param path The path of the file.
     *
     * @throws IOException If an I/O error occurs while writing the file.
     */
    @Override
    public void saveAs(String path) throws IOException {
        ImageIO.write(image, "png", new File(path));
    }

    /**
     * Gives this image as a BufferedImage.
     *
     * @return The adapted BufferedImage.
     */
    @Override
    public BufferedImage asBufferedImage() {
        return this.image;
    }

    /**
     * Gives the adapted BufferedImage.
     *
     * @return The adapted BufferedImage.
     */
    public BufferedImage getBufferedImage() {
        return image;
    }
}