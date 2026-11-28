package com.galgo.operators.selection;
import com.galgo.core.Individual;
import java.util.List;

/** Selects individuals from the population for reproduction. */
public interface SelectionStrategy<T> { Individual<T> select(List<Individual<T>> population); }