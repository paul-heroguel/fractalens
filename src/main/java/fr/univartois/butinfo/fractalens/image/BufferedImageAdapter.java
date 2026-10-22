package fr.univartois.butinfo.fractalens.image;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Adapter allowing a BufferedImage to be manipulated using the IFractalImage interface.
 */
public class BufferedImageAdapter implements IFractalImage {

    private final BufferedImage image;

    public BufferedImageAdapter(BufferedImage image) {
        this.image = image;
    }

    @Override
    public int getHeight() {
        return image.getHeight();
    }

    @Override
    public int getWidth() {
        return image.getWidth();
    }

    @Override
    public void setColor(int row, int column, Color color) {
        image.setRGB(column, row, color.getRGB());
    }

    @Override
    public void saveAs(String path) throws IOException {
        ImageIO.write(image, "png", new File(path));
    }

    @Override
    public BufferedImage asBufferedImage() {
        return this.image;
    }

    public BufferedImage getBufferedImage() {
        return image;
    }
}