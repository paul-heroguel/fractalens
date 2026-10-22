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

class MultiJuliaSequence extends AbstractComplexSequence {
    - c : IComplex
    - p : int
    + MultiJuliaSequence(z0 : IComplex, c : IComplex, p : int, maxIterations : int)
    + computeNext(previous : IComplex) : IComplex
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
    + {abstract} saveAs(path : String) : void
}

class BufferedImageAdapter implements IFractalImage {
    - image : BufferedImage
    + BufferedImageAdapter(image : BufferedImage)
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
}

FractalGeneratorBuilder --> FractalGenerator : << builds >>
FractalGeneratorBuilder --> ComplexSequenceType : << uses >>
FractalGeneratorBuilder --> ColorPalette : << uses >>

' ---------- '
' Animations '
' ---------- '

class AnimatedFractalGenerator implements IFractalGenerator {
    + addGenerator(generator : IFractalGenerator) : void
    + getGenerators() : List<IFractalGenerator>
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
    + {static} createZoomAnimation(baseBuilder : FractalGeneratorBuilder, initialScale : double, zoomFactor : double, frameCount : int) : AnimatedFractalGenerator
}

class RotationAnimationGeneratorFactory {
    + {static} createRotationAnimation(baseBuilder : FractalGeneratorBuilder, constant : IComplex, angleStep : double, frameCount : int) : AnimatedFractalGenerator
}

ZoomAnimationGeneratorFactory --> AnimatedFractalGenerator : << creates >>
RotationAnimationGeneratorFactory --> AnimatedFractalGenerator : << creates >>
ZoomAnimationGeneratorFactory --> FractalGeneratorBuilder : << uses >>
RotationAnimationGeneratorFactory --> FractalGeneratorBuilder : << uses >>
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
| Command-line interface                      |                              |                              |

## Team

This project has been developed by:

- Aïssa Bezzaouya
- Adam Bierent
- Paul Heroguel
- Aya Khemmou
