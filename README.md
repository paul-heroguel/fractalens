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
}

interface IComplexPlane {
    + {abstract} asComplex(row : int, column : int) : IComplex
}

IComplexPlane --> IComplex : << creates >>

class Complex implements IComplex {
    - realPart : double
    - imaginaryPart : double

    + Complex(realPart : double, imaginaryPart : double)
    + getRealPart() : double
    + getImaginaryPart() : double
    + abs() : double
    + negate() : IComplex
    + conjugate() : IComplex
    + add(other : IComplex) : IComplex
    + subtract(other : IComplex) : IComplex
    + multiply(value : double) : IComplex
    + multiply(other : IComplex) : IComplex
    + divide(other : IComplex) : IComplex
}

class ComplexPlane implements IComplexPlane {
    - width : int
    - height : int

    + ComplexPlane(width : int, height : int)
    + asComplex(row : int, column : int) : IComplex
}

' ----------------- '
' Complex Sequences '
' ----------------- '

interface IComplexSequence extends Iterable<IComplex> {
    + {abstract} computeNext(previous : IComplex) : IComplex
    + {abstract} iterator() : Iterator<IComplex>
}

IComplexSequence --> IComplex : << generates >>

abstract class AbstractComplexSequence implements IComplexSequence {
    - initialComplex : IComplex
    - maxIterations : int

    # AbstractComplexSequence(initialComplex : IComplex, maxIterations : int)
    + getInitialComplex() : IComplex
    + getMaxIterations() : int
    + iterator() : Iterator<IComplex>
}

class JuliaSequence extends AbstractComplexSequence {
    - constant : IComplex

    + JuliaSequence(initialComplex : IComplex, constant : IComplex, maxIterations : int)
    + computeNext(previous : IComplex) : IComplex
}

class ComplexSequenceIterator {
    - {static} DIVERGENCE_THRESHOLD : double
    - sequence : IComplexSequence
    - maxIterations : int
    - current : IComplex
    - iterations : int

    + ComplexSequenceIterator(sequence : IComplexSequence, first : IComplex, maxIterations : int)
    + hasNext() : boolean
    + next() : IComplex
}

AbstractComplexSequence --> ComplexSequenceIterator : << creates >>
ComplexSequenceIterator o--> "1" IComplexSequence
ComplexSequenceIterator ..|> "Iterator<IComplex>"

' -------------- '
' Image Handling '
' -------------- '

interface IFractalImage {
    + {abstract} getHeight() : int
    + {abstract} getWidth() : int
    + {abstract} setColor(row : int, column : int, color : Color) : void
    + {abstract} saveAs(path : String) : void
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
```

## Feature list

| Features                                               | Design Pattern(s) (?)       | Author(s) |
|--------------------------------------------------------|-----------------------------|-----------|
| Complex number                                         |                             | Aya Khemmou |
| Default complex plane                                  |                             | Aïssa Bezzaouya |
| Scaled complex plane                                   |                             |           |
| Translated complex plane                               |                             |           |
| Sequence of complex numbers                            | Template Method             | Adam Bierent |
| Iterator over a sequence of complex numbers            | Iterator                    | Paul Heroguel |
| Julia sequence                                         | Template Method             | Adam Bierent |
| Mandelbrot sequence                                    |                             |           |
| Multijulia sequence                                    |                             |           |
| Multibrot sequence                                     |                             |           |
| Generic sequences                                      |                             |           |
| Color palette                                          |                             |           |
| Grey scale palette                                     |                             |           |
| Red/Green/Blue/... scale palette                       |                             |           |
| Inverted color palette                                 |                             |           |
| Gradient-based color palette                           |                             |           |
| Predefined color palette                               |                             |           |
| `BufferedImage` used as an `IFractalImage`             |                             |           |
| Static image generation                                |                             |           |
| Scale-based animated image generation                  |                             |           |
| Rotation-based animated image generation               |                             |           |
| Configuration of the fractal generator                 |                             |           |
| Command-line interface                                 |                             |           |

## Team

This project has been developed by:

- Aïssa Bezzaouya
- Adam Bierent
- Paul Heroguel
- Aya Khemmou
