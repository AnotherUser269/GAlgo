package com.galgo.operators.fitness;

import com.galgo.core.Individual;
/** Evaluates the quality of an individual solution. */
public interface FitnessFunction<T> { double evaluate(Individual<T> individual); }