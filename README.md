# FractaLens - A Fractal Generator Library Developed in Lens.

This project provides a *Java* library for generating fractal images.
It allows users to choose from a variety of complex sequences, including the
Julia set, Mandelbrot set, and other generalized sequences, to create
static or animated fractal images using different color palettes and
transformations.

## Overview

This library is composed of the following classes:

```plantuml
hide empty members

' --------------- '
' Complex Numbers '
' --------------- '

interface IComplex {
    + {abstract} getRealPart() : double
    + {abstract} getImaginaryPart() : double
    + {abstract} abs() : double
    + {abstract} negate() : IComplex
    + {abstract} conjugate() : IComplex
    + {abstract} add(other : IComplex) : IComplex
    + {abstract} subtract(other : IComplex) : IComplex
    + {abstract} multiply(value : double) : IComplex
    + {abstract} multiply(other : IComplex) : IComplex
    + {abstract} divide(other : IComplex) : IComplex
    + {abstract} power(exponent : int) : IComplex
}

class Complex implements IComplex {
    - realPart : double
    - imaginaryPart : double

    + Complex(realPart : double, imaginaryPart : double)
    + power(exponent : int) : IComplex
    + equals(object : Object) : boolean
    + hashCode() : int
}

' -------------- '
' Complex Planes '
' -------------- '

interface IComplexPlane {
    + {abstract} asComplex(row : int, column : int) : IComplex
}

IComplexPlane --> IComplex : << creates >>

class ComplexPlane implements IComplexPlane {
    - width : int
    - height : int

    + ComplexPlane(width : int, height : int)
    + asComplex(row : int, column : int) : IComplex
}

class ScaleComplexPlane implements IComplexPlane {
    - scale : double

    + ScaleComplexPlane(plane : IComplexPlane, scale : double)
    + asComplex(row : int, column : int) : IComplex
}

class TranslateComplexPlane implements IComplexPlane {
    - offset : IComplex

    + TranslateComplexPlane(plane : IComplexPlane, offset : IComplex)
    + asComplex(row : int, column : int) : IComplex
}

ScaleComplexPlane o--> "1" IComplexPlane : - plane
TranslateComplexPlane o--> "1" IComplexPlane : - plane

' ----------------- '
' Complex Sequences '
' ----------------- '

interface IComplexSequence {
    + {abstract} computeNext(previous : IComplex) : IComplex
    + {abstract} iterator() : Iterator<IComplex>
}

IComplexSequence ..|> "Iterable<IComplex>"
IComplexSequence --> IComplex : << generates >>

class ComplexSequenceIterator {
    - {static} DIVERGENCE_THRESHOLD : double
    - maxIterations : int
    - current : IComplex
    - iterations : int

    + ComplexSequenceIterator(sequence : IComplexSequence, first : IComplex, maxIterations : int)
    + hasNext() : boolean
    + next() : IComplex
}

ComplexSequenceIterator ..|> "Iterator<IComplex>"
ComplexSequenceIterator o--> "1" IComplexSequence : - sequence

abstract class AbstractComplexSequence implements IComplexSequence {
    - initialComplex : IComplex
    - maxIterations : int

    # AbstractComplexSequence(initialComplex : IComplex, maxIterations : int)
    + getInitialComplex() : IComplex
    + getMaxIterations() : int
    + iterator() : Iterator<IComplex>
}

AbstractComplexSequence --> ComplexSequenceIterator : << creates >>

class JuliaSequence extends AbstractComplexSequence {
    - constant : IComplex
    + JuliaSequence(initialComplex : IComplex, constant : IComplex, maxIterations : int)
    + computeNext(previous : IComplex) : IComplex
}

class MultiJuliaSequence extends GenericComplexSequence {
    + MultiJuliaSequence(z0 : IComplex, c : IComplex, p : int, maxIterations : int)
}

class MandelbrotSequence extends AbstractComplexSequence {
    + MandelbrotSequence(initialComplex : IComplex, maxIterations : int)
    + computeNext(previous : IComplex) : IComplex
}

class MandelbrotGeneralizedSequence extends AbstractComplexSequence {
    - exponent : int
    + MandelbrotGeneralizedSequence(initialComplex : IComplex, maxIterations : int, exponent : int)
    + computeNext(previous : IComplex) : IComplex
}

class BurningShipSequence extends AbstractComplexSequence {
    - constant : IComplex
    + BurningShipSequence(initial : IComplex, constant : IComplex, maxIterations : int)
    + computeNext(previous : IComplex) : IComplex
}

class GeneralizedBurningShipSequence extends AbstractComplexSequence {
    - constant : IComplex
    - power : int
    + GeneralizedBurningShipSequence(initial : IComplex, constant : IComplex, power : int, maxIterations : int)
    + computeNext(previous : IComplex) : IComplex
}

class TricornSequence extends AbstractComplexSequence {
    - constant : IComplex
    + TricornSequence(initialComplex : IComplex, constant : IComplex, maxIterations : int)
    + computeNext(previous : IComplex) : IComplex
}

class GeneralizedTricornSequence extends AbstractComplexSequence {
    - constant : IComplex
    - power : int
    + GeneralizedTricornSequence(initialComplex : IComplex, constant : IComplex, power : int, maxIterations : int)
    + computeNext(previous : IComplex) : IComplex
}

class GenericComplexSequence implements IComplexSequence {
    - z0 : IComplex
    - nextFunction : BinaryOperator<IComplex>
    - maxIterations : int
    + GenericComplexSequence(z0 : IComplex, nextFunction : BinaryOperator<IComplex>, maxIterations : int)
    + computeNext(previous : IComplex) : IComplex
    + iterator() : Iterator<IComplex>
}

enum ComplexSequenceType {
    JULIA
    JULIA_SPIRAL
    MANDELBROT
    MULTI_JULIA
    MULTIBROT
    BURNING_SHIP
    GENERALIZED_BURNING_SHIP
    TRICORN
    GENERALIZED_TRICORN
    CUBIC
    - sequenceFactory : BiFunction<IComplex, Integer, IComplexSequence>
    + getSequenceFactory() : BiFunction<IComplex, Integer, IComplexSequence>
}

ComplexSequenceType --> IComplexSequence : << creates >>

' -------------- '
' Color Palettes '
' -------------- '

interface IColorPalette {
    + {abstract} getColor(iterations : int, maxIterations : int) : Color
}

class GrayscaleColorPalette implements IColorPalette {
    + getColor(nbIterations : int, maxIterations : int) : Color
}

class GradientColorPalette implements IColorPalette {
    - startColor : Color
    - endColor : Color
    + GradientColorPalette(startColor : Color, endColor : Color)
    + getColor(nbIterations : int, maxIterations : int) : Color
}

class FixedColorPalette implements IColorPalette {
    - {static} COLORS : Color[]
    + getColor(iterations : int, maxIterations : int) : Color
}

class MaskColorPalette implements IColorPalette {
    - keepRed : boolean
    - keepGreen : boolean
    - keepBlue : boolean
    + MaskColorPalette(palette : IColorPalette, keepRed : boolean, keepGreen : boolean, keepBlue : boolean)
    + getColor(iterations : int, maxIterations : int) : Color
}

class InvertedColorPaletteDecorator implements IColorPalette {
    + InvertedColorPaletteDecorator(decoratedPalette : IColorPalette)
    + getColor(nbIterations : int, maxIterations : int) : Color
}

class CosineColorPalette implements IColorPalette {
    - period : double
    - greenShift : double
    - blueShift : double
    + CosineColorPalette(period : double, greenShift : double, blueShift : double)
    + getColor(nbIterations : int, maxIterations : int) : Color
    - {static} component(t : double) : int
}

MaskColorPalette o--> "1" IColorPalette : - palette
InvertedColorPaletteDecorator o--> "1" IColorPalette : - decoratedPalette

enum ColorPalette {
    GRAYSCALE
    INVERTED_GRAYSCALE
    FIRE_GRADIENT
    OCEAN_GRADIENT
    NEON_GRADIENT
    RED_MASK
    GREEN_MASK
    BLUE_MASK
    FIXED_PALETTE
    INVERTED_NATURE
    SUNSET_GRADIENT
    PINK_GRADIENT
    COPPER_ICE
    - factory : Function<Integer, IColorPalette>
    + createPalette(maxIterations : int) : IColorPalette
}

ColorPalette --> IColorPalette : << creates >>

' -------------- '
' Image Handling '
' -------------- '

interface IFractalImage {
    + {abstract} getHeight() : int
    + {abstract} getWidth() : int
    + {abstract} setColor(row : int, column : int, color : Color) : void
    + {abstract} asBufferedImage() : BufferedImage
    + saveAs(path : String) : void
}

class BufferedImageAdapter implements IFractalImage {
    - image : BufferedImage
    + BufferedImageAdapter(image : BufferedImage)
    + asBufferedImage() : BufferedImage
    + getBufferedImage() : BufferedImage
}

' ------------------ '
' Fractal Generation '
' ------------------ '

interface IFractalGenerator {
    + {abstract} generateImage() : IFractalImage
    + {abstract} computePixelColor(row : int, column : int) : Color
    + {abstract} saveImage() : void
}

IFractalGenerator --> IFractalImage : << produces >>
IFractalGenerator --> IComplexSequence : << uses >>

class FractalGenerator implements IFractalGenerator {
    - {static} LOGGER : Logger
    - width : int
    - height : int
    - plane : IComplexPlane
    - sequenceFactory : BiFunction<IComplex, Integer, IComplexSequence>
    - maxIterations : int
    - palette : IColorPalette
    - outputPath : String
    - image : IFractalImage

    + FractalGenerator(builder : FractalGeneratorBuilder)
    + generateImage() : IFractalImage
    + computePixelColor(row : int, column : int) : Color
    + saveImage() : void
}

FractalGenerator --> IComplexPlane : << uses >>
FractalGenerator --> IColorPalette : << uses >>
FractalGenerator --> BufferedImageAdapter : << creates >>

class FractalGeneratorBuilder {
    - width : int
    - height : int
    - maxIterations : int
    - zoom : double
    - center : IComplex
    - palette : IColorPalette
    - paletteType : ColorPalette
    - outputPath : String
    - sequenceFactory : BiFunction<IComplex, Integer, IComplexSequence>

    + setSize(width : int, height : int) : FractalGeneratorBuilder
    + setMaxIterations(maxIterations : int) : FractalGeneratorBuilder
    + setZoom(zoom : double) : FractalGeneratorBuilder
    + setCenter(center : IComplex) : FractalGeneratorBuilder
    + setPalette(palette : IColorPalette) : FractalGeneratorBuilder
    + setPalette(palette : ColorPalette) : FractalGeneratorBuilder
    + setOutputPath(outputPath : String) : FractalGeneratorBuilder
    + setSequence(sequenceFactory : BiFunction<IComplex, Integer, IComplexSequence>) : FractalGeneratorBuilder
    + setSequence(type : ComplexSequenceType) : FractalGeneratorBuilder
    + build() : FractalGenerator
    + buildZoomAnimation(nbFrames : int, zoomFactor : double, delay : int, loop : boolean) : AnimatedGifGenerator
    + buildRotationAnimation(constant : IComplex, angleStep : double, frameCount : int) : AnimatedFractalGenerator
}

FractalGeneratorBuilder --> FractalGenerator : << builds >>
FractalGeneratorBuilder --> ComplexSequenceType : << uses >>
FractalGeneratorBuilder --> ColorPalette : << uses >>

' ---------- '
' Animations '
' ---------- '

class AnimatedFractalGenerator implements IFractalGenerator {
    - outputPath : String
    - delayMs : int
    + addGenerator(generator : IFractalGenerator) : void
    + getGenerators() : List<IFractalGenerator>
    + setOutputPath(outputPath : String) : void
    + setDelayMs(delayMs : int) : void
    + generateImage() : IFractalImage
    + computePixelColor(row : int, column : int) : Color
    + saveImage() : void
}

AnimatedFractalGenerator o--> "*" IFractalGenerator : - generators

class AnimatedGifGenerator implements IFractalGenerator {
    - outputPath : String
    - delay : int
    - loop : boolean
    + AnimatedGifGenerator(generators : List<IFractalGenerator>, outputPath : String, delay : int, loop : boolean)
    + generateImage() : IFractalImage
    + computePixelColor(row : int, column : int) : Color
    + saveImage() : void
}

AnimatedGifGenerator o--> "*" IFractalGenerator : - generators

class ZoomAnimationGeneratorFactory {
    + {static} createZoomAnimation(baseBuilder : FractalGeneratorBuilder, initialScale : double, zoomFactor : double) : AnimatedFractalGenerator
    + {static} createZoomAnimation(baseBuilder : FractalGeneratorBuilder, initialScale : double, zoomFactor : double, frameCount : int) : AnimatedFractalGenerator
}

class RotationAnimationGeneratorFactory {
    + {static} createRotationAnimation(baseBuilder : FractalGeneratorBuilder, constant : IComplex, angleStep : double, frameCount : int) : AnimatedFractalGenerator
}

ZoomAnimationGeneratorFactory --> AnimatedFractalGenerator : << creates >>
RotationAnimationGeneratorFactory --> AnimatedFractalGenerator : << creates >>
ZoomAnimationGeneratorFactory --> FractalGeneratorBuilder : << uses >>
RotationAnimationGeneratorFactory --> FractalGeneratorBuilder : << uses >>
FractalGeneratorBuilder --> AnimatedGifGenerator : << builds >>
FractalGeneratorBuilder --> AnimatedFractalGenerator : << builds >>

' ---------------------- '
' Command-line interface '
' ---------------------- '

enum ImageType {
    IMAGE
    ZOOM
    ROTATION
}

class Fractalens {
    - {static} ZOOM_FACTOR : double
    - {static} ROTATION_CONSTANT : double
    - fractalName : ComplexSequenceType
    - height : int
    - width : int
    - scale : double
    - focusX : double
    - focusY : double
    - nbIterations : int
    - paletteName : ColorPalette
    - type : ImageType
    - imageCount : int
    - output : String
    - help : boolean

    + Fractalens()
    + {static} main(args : String[]) : void
    ~ {static} createCommandLine() : CommandLine
    + call() : Integer
    - generateImage(builder : FractalGeneratorBuilder) : void
    - generateZoom(builder : FractalGeneratorBuilder) : void
    - generateRotation(builder : FractalGeneratorBuilder) : void
}

Fractalens ..|> "Callable<Integer>"
Fractalens --> ImageType : << uses >>
Fractalens --> ComplexSequenceType : << uses >>
Fractalens --> ColorPalette : << uses >>
Fractalens --> FractalGeneratorBuilder : << configures >>
Fractalens --> ZoomAnimationGeneratorFactory : << uses >>
Fractalens --> RotationAnimationGeneratorFactory : << uses >>
```

## Command-line usage

The application is run from the command line. The options are read with the
[picocli](https://picocli.info) library, and the fractal generator is then configured
with `FractalGeneratorBuilder`.

With Gradle, the options are given after `--args`:

```bash
./gradlew run --args="-f MANDELBROT -w 800 -h 600 -o mandelbrot.png"
```

If no option is given, or if an option is wrong, the help message is displayed.
It can also be displayed with `--help` (`-h` is used for the height of the image).

| Option                         | Description                                                 | Default       |
|--------------------------------|-------------------------------------------------------------|---------------|
| `-f`, `--fractal-name <name>`  | The name of the fractal (a constant of `ComplexSequenceType`) | `JULIA`     |
| `-h`, `--height <pixels>`      | The height of the image, in pixels                          | `600`         |
| `-w`, `--width <pixels>`       | The width of the image, in pixels                           | `800`         |
| `-s`, `--scale <zoom>`         | The scale to apply on the image                             | `0.004`       |
| `-x`, `--focus-x <number>`     | The real part of the center of the image                    | `0`           |
| `-y`, `--focus-y <number>`     | The imaginary part of the center of the image               | `0`           |
| `-n`, `--nb-iterations <number>` | The maximum number of iterations                          | `100`         |
| `-p`, `--palette-name <name>`  | The name of the palette (a constant of `ColorPalette`)      | `GRAYSCALE`   |
| `-t`, `--type <type>`          | `IMAGE` (single image), `ZOOM` (progressive zoom) or `ROTATION` | `IMAGE`   |
| `-i`, `--image-count <number>` | The number of images to generate for the animations         | `30`          |
| `-o`, `--output <file>`        | The name of the output file                                 | `fractal.png` |
| `--help`                       | Shows the help message                                      |               |

The names of the fractals and of the palettes can also be written in lower case.

- Fractals: `JULIA`, `JULIA_SPIRAL`, `MANDELBROT`, `MULTI_JULIA`, `MULTIBROT`,
  `BURNING_SHIP`, `GENERALIZED_BURNING_SHIP`, `TRICORN`, `GENERALIZED_TRICORN`, `CUBIC`.
- Palettes: `GRAYSCALE`, `INVERTED_GRAYSCALE`, `FIRE_GRADIENT`, `OCEAN_GRADIENT`,
  `NEON_GRADIENT`, `RED_MASK`, `GREEN_MASK`, `BLUE_MASK`, `FIXED_PALETTE`,
  `INVERTED_NATURE`, `SUNSET_GRADIENT`, `PINK_GRADIENT`, `COPPER_ICE`.

For a zoom, the scale is multiplied by 0.95 between two images. For a rotation, the
constant c of the Julia sequence starts at 0.7885 + 0i and makes a full turn.

### Images of the SAÉ

```bash
# Sprint 2: Julia (c = -0.4 + 0.6i) in grayscale
./gradlew run --args="-f JULIA -w 800 -h 600 -n 100 -s 0.004 -p GRAYSCALE -o julia.png"

# Sprint 3: Julia (c = -0.4 + 0.6i) with an inverted palette
./gradlew run --args="-f JULIA -w 800 -h 800 -n 250 -s 0.001 -x 0.1 -y 0.6 -p INVERTED_GRAYSCALE -o julia1.png"

# Sprint 3: Julia (c = 0.285 + 0.01i) with a mask
./gradlew run --args="-f JULIA_SPIRAL -w 800 -h 800 -n 250 -s 0.001 -x -0.47 -y -0.21 -p RED_MASK -o julia2.png"

# Sprint 4: Mandelbrot
./gradlew run --args="-f MANDELBROT -w 600 -h 800 -n 250 -s 0.001 -x -0.75 -y 0 -o mandelbrot.png"

# Sprint 4: Burning Ship
./gradlew run --args="-f BURNING_SHIP -w 800 -h 800 -n 64 -s 0.0001 -x -1.755 -y -0.03 -p SUNSET_GRADIENT -o burning-ship.png"

# Sprint 4: sequence defined with a lambda expression (z^3 + c)
./gradlew run --args="-f CUBIC -w 800 -h 800 -n 150 -s 0.003 -p PINK_GRADIENT -o fractal-lambda.png"

# Sprint 6: zoom on the Mandelbrot fractal
./gradlew run --args="-f MANDELBROT -t ZOOM -i 90 -w 800 -h 600 -n 150 -s 0.005 -x -0.743643887037151 -y 0.131825904205330 -p OCEAN_GRADIENT -o mandelbrot_zoom.gif"

# Sprint 6: rotation of the Julia fractal (c = 0.7885 + 0i)
./gradlew run --args="-f JULIA -t ROTATION -i 36 -w 800 -h 600 -n 150 -s 0.004 -p FIXED_PALETTE -o julia_rotation.gif"

# Bonus: a mini Mandelbrot hidden in the "elephant valley"
./gradlew run --args="-f MANDELBROT -w 1200 -h 900 -n 400 -s 4.10273e-07 -x 0.2974852918394468 -y 0.018117499865544662 -p COPPER_ICE -o mandelbrot_elephant.png"

# Bonus: the endless spiral around a fixed point of the Julia fractal (c = 0.285 + 0.01i)
./gradlew run --args="-f JULIA_SPIRAL -w 1200 -h 900 -n 400 -s 4.4041e-05 -x 0.47353729561814784 -y 0.18894516327019664 -p COPPER_ICE -o julia_spiral.png"

# Bonus: the whole fractal of the cubic sequence (z^3 + c)
./gradlew run --args="-f CUBIC -w 1200 -h 900 -n 50 -s 0.0025 -p COPPER_ICE -o cubic.png"
```

## Feature list

| Features                                    | Design Pattern(s) (?)        | Author(s)                    |
|---------------------------------------------|------------------------------|------------------------------|
| Complex number                              |                              | Aya Khemmou                  |
| Default complex plane                       |                              | Aïssa Bezzaouya              |
| Scaled complex plane                        | Decorator                    | Aïssa Bezzaouya              |
| Translated complex plane                    | Decorator                    | Aïssa Bezzaouya              |
| Sequence of complex numbers                 | Strategy, Template Method    | Adam Bierent                 |
| Iterator over a sequence of complex numbers | Iterator                     | Paul Heroguel                |
| Julia sequence                              | Template Method              | Adam Bierent                 |
| Mandelbrot sequence                         | Template Method              | Aya Khemmou                  |
| Multijulia sequence                         | Template Method              | Adam Bierent                 |
| Multibrot sequence                          | Template Method              | Aya Khemmou                  |
| Burning Ship sequence (and generalized)     | Template Method              | Aïssa Bezzaouya              |
| Tricorn sequence (and generalized)          | Template Method              | Paul Heroguel                |
| Generic sequences                           | Strategy (lambda expression) | Adam Bierent                 |
| Enumeration of the complex sequences        |                              | Paul Heroguel                |
| Color palette                               | Strategy                     | Aïssa Bezzaouya              |
| Grey scale palette                          | Strategy                     | Adam Bierent                 |
| Red/Green/Blue/... scale palette            | Decorator                    | Aïssa Bezzaouya              |
| Inverted color palette                      | Decorator                    | Adam Bierent                 |
| Gradient-based color palette                | Strategy                     | Paul Heroguel                |
| Predefined color palette                    | Strategy                     | Aya Khemmou                  |
| Enumeration of the color palettes           |                              | Adam Bierent                 |
| `BufferedImage` used as an `IFractalImage`  | Adapter                      | Adam Bierent                 |
| Static image generation                     |                              | Paul Heroguel                |
| Composite of fractal generators             | Composite                    | Adam Bierent                 |
| Scale-based animated image generation       | Composite, Static Factory    | Adam Bierent                 |
| Rotation-based animated image generation    | Composite, Static Factory    | Paul Heroguel                |
| Animated GIF generation                     | Composite                    | Aya Khemmou                  |
| Configuration of the fractal generator      | Builder                      | Aya Khemmou, Aïssa Bezzaouya |
| Command-line interface                      |                              | Paul Heroguel                |

## Team

This project has been developed by:

- Aïssa Bezzaouya
- Adam Bierent
- Paul Heroguel
- Aya Khemmou
