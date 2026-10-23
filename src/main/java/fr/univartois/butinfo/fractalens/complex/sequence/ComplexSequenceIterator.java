/*
 * FractaLens - A Fractal Generator Library Developed in Lens.
 * Copyright (c) 2022-2026 Romain Wallon - Université d'Artois.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to
 * deal in the Software without restriction, including without limitation the
 * rights to use, copy, modify, merge, publish, distribute, sublicense, and/or
 * sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
 * IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR
 * OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE
 * USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package fr.univartois.butinfo.fractalens.complex.sequence;

import java.util.Iterator;
import java.util.NoSuchElementException;

import fr.univartois.butinfo.fractalens.complex.IComplex;

/**
 * The ComplexSequenceIterator class allows to iterate over the terms of any complex
 * sequence, until the sequence diverges or a maximum number of iterations is reached.
 * This iterator only depends on the {@link IComplexSequence} interface, so that it can
 * be reused for any complex sequence.
 *
 * @author Paul Heroguel
 *
 * @version 0.1.0
 */
public class ComplexSequenceIterator implements Iterator<IComplex> {

    /**
     * The threshold above which the sequence is considered as diverging.
     */
    private static final double DIVERGENCE_THRESHOLD = 2;

    /**
     * The sequence used to compute the terms.
     */
    private final IComplexSequence sequence;

    /**
     * The maximum number of iterations to perform.
     */
    private final int maxIterations;

    /**
     * The last computed term of the sequence.
     */
    private IComplex current;

    /**
     * The number of iterations performed so far.
     */
    private int iterations;

    /**
     * Creates a new ComplexSequenceIterator.
     *
     * @param sequence The sequence used to compute the terms.
     * @param first The first term of the sequence.
     * @param maxIterations The maximum number of iterations to perform.
     */
    public ComplexSequenceIterator(IComplexSequence sequence, IComplex first, int maxIterations) {
        this.sequence = sequence;
        this.current = first;
        this.maxIterations = maxIterations;
        this.iterations = 0;
    }

    /**
     * Checks whether there is a next term: the maximum number of iterations is not reached
     * and the modulus of the current term is not greater than 2.
     *
     * @return Whether there is a next term in the sequence.
     */
    @Override
    public boolean hasNext() {
        return (iterations < maxIterations) && (current.abs() <= DIVERGENCE_THRESHOLD);
    }

    /**
     * Gives the current term of the sequence, and computes the next one.
     *
     * @return The current term of the sequence.
     *
     * @throws NoSuchElementException If there is no more term in the sequence.
     */
    @Override
    public IComplex next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more terms to compute in this sequence.");
        }
        IComplex val = current;
        current = sequence.computeNext(current);
        iterations++;
        return val;
    }

}
