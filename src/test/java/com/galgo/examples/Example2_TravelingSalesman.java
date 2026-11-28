package com.galgo.examples;

import com.galgo.config.GAlgoBuilder;
import com.galgo.core.Individual;
import com.galgo.operators.crossover.OrderCrossover;
import com.galgo.operators.mutation.SwapMutation;
import java.util.*;
import java.util.stream.*;

/** Example 2: Solves the Traveling Salesman Problem (TSP) for 10 cities. */
public class Example2_TravelingSalesman {
    private static final int NUM_CITIES = 10;
    private static final double[][] DISTANCE_MATRIX = generateRandomCities(NUM_CITIES);

    public static void main(String[] args) {
        GAlgoBuilder<Integer> builder = new GAlgoBuilder<>();
        builder.populationSize(100).mutationRate(0.2).crossoverRate(0.9)
                .crossover(new OrderCrossover<>()) // Crucial for valid permutations
                .mutation(new SwapMutation<>())
                .fitnessFunction(ind -> {
                    double dist = 0; List<Integer> route = ind.getGenome();
                    for (int i = 0; i < route.size(); i++) dist += DISTANCE_MATRIX[route.get(i)][route.get((i + 1) % route.size())];
                    return 1.0 / dist; // Minimize distance -> Maximize fitness
                })
                .genomeInitializer(() -> {
                    List<Integer> cities = IntStream.range(0, NUM_CITIES).boxed().collect(Collectors.toList());
                    Collections.shuffle(cities); return cities;
                });

        Individual<Integer> best = builder.build().evolve();
        System.out.println("Shortest Distance: " + (1.0 / best.getFitness()));
    }
    private static double[][] generateRandomCities(int n) {
        Random rand = new Random(); double[][] cities = new double[n][2];
        for (int i = 0; i < n; i++) { cities[i][0] = rand.nextDouble() * 100; cities[i][1] = rand.nextDouble() * 100; }
        double[][] dist = new double[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) dist[i][j] = Math.hypot(cities[i][0]-cities[j][0], cities[i][1]-cities[j][1]);
        return dist;
    }
}