# GAlgo

GAlgo is a clean, extensible, and DSL-friendly Genetic Algorithm library for Java. Designed with a focus on clean architecture, it leverages the Builder and Strategy design patterns to provide a highly customizable evolutionary computation framework.

*Developed as a university project by Leontiev Mikhail IKBO-31-25.*

## Features

- **Fluent Builder API**: Intuitive configuration of algorithm parameters.
- **String-based DSL**: Configure algorithms using `IF [condition] THEN [action]` statements.
- **Extensible Operators**: Easily plug in custom Crossover, Mutation, Selection, and Termination strategies.
- **Type-Safe & Generic**: Works with any data type (`Boolean`, `Integer`, `Double`, or custom objects).
- **Built-in Strategies**: Includes implementations like Order Crossover (for TSP), Tournament Selection, and Bit-Flip Mutation.

## Project Structure

```text
galgo/
├── .gitignore
├── LICENSE
├── pom.xml
├── README.md
│
└── src/
    ├── main/java/com/galgo/
    │   ├── core/             # Core engine (GeneticAlgorithm, Individual)
    │   ├── config/           # Builder and DSL parser
    │   └── operators/        # Strategies (crossover, mutation, selection, termination)
    │
    └── test/java/com/galgo/  # JUnit 5 tests and usage examples
```

## Quick Start
- Using the Fluent Builder

```Java
// imports: com.galgo.core.*, com.galgo.config.*, com.galgo.operators.*, java.util.*
Random random = new Random();

GAlgoBuilder<Double> builder = new GAlgoBuilder<>();

GeneticAlgorithm<Double> ga = builder
        .populationSize(100)
        .mutationRate(0.1)
        .crossover(new UniformCrossover<>())
        .mutation(new RandomResetMutation<>(() -> random.nextDouble() * 10 - 5))
        .fitnessFunction(ind -> {
            double sum = 0;
            for (double x : ind.getGenome()) sum += x * x;
            return 1.0 / (1.0 + sum);          // минимизация суммы квадратов
        })
        .genomeInitializer(() -> {
            List<Double> genes = new ArrayList<>();
            for (int i = 0; i < 5; i++) genes.add(random.nextDouble() * 10 - 5);
            return genes;
        })
        .build();

Individual<Double> best = ga.evolve();
System.out.println("Best fitness: " + best.getFitness());
```

- Using the String DSL

```Java
GAlgoBuilder<Boolean> builder = GAlgoDSL.parse(
        "IF population THEN 50 IF mutation_rate THEN 0.05 IF crossover THEN UNIFORM IF max_generations THEN 100"
);

builder.fitnessFunction(ind -> {
int x = 0;
        for (boolean b : ind.getGenome()) x = (x << 1) | (b ? 1 : 0);
        return x * x;                       // максимизация x^2, x in [0,31]
    })
            .genomeInitializer(() -> {
List<Boolean> genes = new ArrayList<>();
Random r = new Random();
        for (int i = 0; i < 5; i++) genes.add(r.nextBoolean());
        return genes;
    })
            .mutation(new BitFlipMutation<>());

Individual<Boolean> best = builder.build().evolve();
System.out.println("Best fitness: " + best.getFitness());
```

## Example: Traveling Salesman Problem (TSP)
Here is how you can solve the TSP using GAlgo's `OrderCrossover` (to maintain valid city permutations) and `SwapMutation`.

```Java
GAlgoBuilder<Integer> builder = new GAlgoBuilder<>();

GeneticAlgorithm<Integer> ga = builder
    .populationSize(100)
    .mutationRate(0.2)
    .crossoverRate(0.9)
    .crossover(new OrderCrossover<>())
    .mutation(new SwapMutation<>())
    .fitnessFunction(ind -> {
        double distance = calculateRouteDistance(ind.getGenome());
        return 1.0 / distance; // GA maximizes fitness, so we invert distance
    })
    .genomeInitializer(() -> {
        List<Integer> cities = IntStream.range(0, NUM_CITIES).boxed().collect(Collectors.toList());
        Collections.shuffle(cities);
        return cities;
    })
    .build();

Individual<Integer> bestRoute = ga.evolve();
System.out.println("Shortest Distance: " + (1.0 / bestRoute.getFitness()));
```

## License
This project is licensed under the MIT License - see the [LICENSE](https://github.com/AnotherUser269/GAlgo/blob/main/LICENSE) file for details.