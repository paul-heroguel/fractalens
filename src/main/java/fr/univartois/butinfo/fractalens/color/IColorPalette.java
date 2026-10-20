package fr.univartois.butinfo.fractalens.color;

import java.awt.Color;

/**
 * The IColorPalette interface defines a strategy for choosing a color
 * based on the number of iterations performed.
 *
 * @author Aissa Bezzaouya
 * @version 0.1.0
 */
public interface IColorPalette {

    /**
     * Determines the color corresponding to a given number of iterations.
     *
     * @param iterations    The number of iterations performed.
     * @param maxIterations The maximum number of iterations allowed.
     * @return The color corresponding to the given iterations.
     */
    Color getColor(int iterations, int maxIterations);
}