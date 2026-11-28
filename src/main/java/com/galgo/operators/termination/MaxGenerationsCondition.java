package com.galgo.operators.termination;
import com.galgo.core.Individual;
import java.util.List;

/** Stops the algorithm after a fixed number of generations. */
public class MaxGenerationsCondition implements TerminationCondition {
    private final int max;
    public MaxGenerationsCondition(int max) { this.max = max; }
    public boolean shouldTerminate(int gen, List<? extends Individual<?>> pop) { return gen >= max; }
}