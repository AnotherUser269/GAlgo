package com.galgo.operators.termination;
import com.galgo.core.Individual;
import java.util.List;

/** Determines when the algorithm should stop evolving. */
public interface TerminationCondition { boolean shouldTerminate(int generation, List<? extends Individual<?>> population); }