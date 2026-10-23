package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * The CosineColorPalette class is a color palette strategy in which the colors repeat
 * in a loop: each component (red, green, blue) follows a cosine of the number of
 * iterations, with a small shift between the components.
 * The points which do not diverge are drawn in black.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
public class CosineColorPalette implements IColorPalette {

    /**
     * The number of iterations needed to make a full loop of the colors.
     */
    private final double period;

    /**
     * The shift applied on the cosine of the green component.
     */
    private final double greenShift;

    /**
     * The shift applied on the cosine of the blue component.
     */
    private final double blueShift;

    /**
     * Creates a new CosineColorPalette.
     *
     * @param period The number of iterations needed to make a full loop of the colors.
     * @param greenShift The shift applied on the cosine of the green component.
     * @param blueShift The shift applied on the cosine of the blue component.
     */
    public CosineColorPalette(double period, double greenShift, double blueShift) {
        this.period = period;
        this.greenShift = greenShift;
        this.blueShift = blueShift;
    }

    /**
     * Determines the color corresponding to a given number of iterations, using the
     * formula {@code 255 * (0.5 + 0.5 * cos(2 * PI * (t + shift)))} for each component,
     * where {@code t} is the number of iterations divided by the period.
     *
     * @param nbIterations The number of iterations performed.
     * @param maxIterations The maximum number of iterations allowed.
     *
     * @return The color corresponding to the given number of iterations.
     */
    @Override
    public Color getColor(int nbIterations, int maxIterations) {
        if (nbIterations >= maxIterations) {
            return Color.BLACK;
        }

        double t = nbIterations / period;

        int red = component(t);
        int green = component(t + greenShift);
        int blue = component(t + blueShift);

        return new Color(red, green, blue);
    }

    /**
     * Computes the value of a component of the color.
     *
     * @param t The position in the loop of the colors.
     *
     * @return The value of the component, between 0 and 255.
     */
    private static int component(double t) {
        return (int) (255 * (0.5 + 0.5 * Math.cos(2 * Math.PI * t)));
    }

}
