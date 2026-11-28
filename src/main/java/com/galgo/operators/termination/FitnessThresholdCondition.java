package com.galgo.operators.termination;
import com.galgo.core.Individual;
import java.util.List;

/** Stops the algorithm once a specific fitness threshold is reached. */
public class FitnessThresholdCondition implements TerminationCondition {
    private final double threshold;
    public FitnessThresholdCondition(double threshold) { this.threshold = threshold; }
    public boolean shouldTerminate(int gen, List<? extends Individual<?>> pop) {
        return pop.stream().mapToDouble(Individual::getFitness).max().orElse(0) >= threshold;
    }
}