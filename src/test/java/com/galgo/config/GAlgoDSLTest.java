package com.galgo.config;

import com.galgo.core.GeneticAlgorithm;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GAlgoDSLTest {

    @Test
    void testParseValidDSL() {
        GAlgoBuilder<Integer> builder = GAlgoDSL.parse(
                "IF population THEN 100 IF mutation_rate THEN 0.1 IF crossover THEN UNIFORM"
        );

        // Build to ensure no exceptions are thrown during parsing and building
        GeneticAlgorithm<Integer> ga = builder
                .fitnessFunction(ind -> 1.0)
                .genomeInitializer(() -> Arrays.asList(1, 2, 3))
                .build();

        assertNotNull(ga);
    }

    @Test
    void testParseEmptyStringReturnsDefaultBuilder() {
        GAlgoBuilder<Integer> builder = GAlgoDSL.parse("");
        assertNotNull(builder);

        // Should still be able to build with mandatory fields
        GeneticAlgorithm<Integer> ga = builder
                .fitnessFunction(ind -> 1.0)
                .genomeInitializer(() -> List.of(1))
                .build();
        assertNotNull(ga);
    }
}