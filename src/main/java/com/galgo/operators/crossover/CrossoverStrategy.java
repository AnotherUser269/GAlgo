package com.galgo.operators.crossover;
import com.galgo.core.Individual;
import java.util.List;

/** Combines the genomes of two parents to produce offspring. */
public interface CrossoverStrategy<T> { List<Individual<T>> crossover(Individual<T> p1, Individual<T> p2); }