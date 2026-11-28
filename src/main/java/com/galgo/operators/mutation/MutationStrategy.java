package com.galgo.operators.mutation;
import com.galgo.core.Individual;

/** Introduces random variations into an individual's genome. */
public interface MutationStrategy<T> { void mutate(Individual<T> individual, double mutationRate); }