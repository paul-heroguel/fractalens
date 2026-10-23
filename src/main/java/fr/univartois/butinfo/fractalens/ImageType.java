package fr.univartois.butinfo.fractalens;

/**
 * The ImageType enumeration lists the types of images that can be generated from the
 * command line.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
public enum ImageType {

    /**
     * A single image of the fractal.
     */
    IMAGE,

    /**
     * An animated GIF zooming progressively on the center of the image.
     */
    ZOOM,

    /**
     * An animated GIF applying a rotation on the constant of the Julia sequence.
     */
    ROTATION

}
