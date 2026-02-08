/**
 * Name: Ilgar Malikov
 * Project: Assignment 1 
 * Class: CSCI 3612 (OOAD) 
 * Date: 2026-02-07
 */


import java.util.Random;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

// This is an example of class
public class Generator { // Public accessibility

    // Class attribute (field)
    // Private accessibility
    private Random r = new Random(); // It is using java.util.Random

    // These integers select which Random to use; public accessibility
    public static final int UTIL_RANDOM = 1;
    public static final int MATH_RANDOM = 2;
    public static final int THREAD_LOCAL = 3;

    // Creates n random doubles in [0,1) using one of the three built-in generators
    public ArrayList<Double> populate(int n, int randNumGen) {
        ArrayList<Double> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            double x;

            // Source: Oracle Java docs
            if (randNumGen == UTIL_RANDOM) {
                // https://docs.oracle.com/javase/8/docs/api/java/util/Random.html
                x = r.nextDouble();
            } else if (randNumGen == MATH_RANDOM) {
                // https://docs.oracle.com/javase/8/docs/api/java/lang/Math.html
                x = Math.random();
            } else {
                // https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/ThreadLocalRandom.html
                x = ThreadLocalRandom.current().nextDouble();
            }

            list.add(x);
        }

        return list;
    }

    // Returns [n, mean, stddev, min, max]
    // Source: https://www.geeksforgeeks.org/java/java-program-to-calculate-standard-deviation/
    public ArrayList<Double> statistics(ArrayList<Double> randomValues) {
        int n = randomValues.size();

        // We are assuming n > 0, so we don't have to worry about division by zero in stddev calculation
        double sum = 0.0;
        double min = randomValues.get(0);
        double max = randomValues.get(0);

        for (double x : randomValues) {
            sum += x;
            if (x < min) min = x;
            if (x > max) max = x;
        }

        double mean = sum / n;

        // std dev
        double sd = 0.0;
        for (double x : randomValues) {
            sd += (x - mean) * (x - mean);
        }
        double stddev = Math.sqrt(sd / (n - 1));

        ArrayList<Double> res = new ArrayList<>();
        res.add((double) n);
        res.add(mean);
        res.add(stddev);
        res.add(min);
        res.add(max);
        return res;
    }

    // Prints stats in a simple table
    public void display(ArrayList<Double> results, boolean headerOn) {
        if (headerOn) {
            System.out.printf("%-8s %-10s %-10s %-10s %-10s%n", "n", "mean", "stddev", "min", "max");
            System.out.println("----------------------------------------------------");
        }

        System.out.printf("%-8.0f %-10.5f %-10.5f %-10.5f %-10.5f%n",
                results.get(0), results.get(1), results.get(2), results.get(3), results.get(4));
    }

    // Runs 3 sample sizes × 3 generators = 9 outputs
    public void execute() {
        int[] nValues = {10, 1000, 100000};
        int[] gens = {UTIL_RANDOM, MATH_RANDOM, THREAD_LOCAL};

        boolean headerPrinted = false;

        for (int n : nValues) {
            for (int gen : gens) {
                System.out.println();
                System.out.println("Generator: " + genName(gen) + " | n = " + n);

                // Object instantiation 
                ArrayList<Double> values = populate(n, gen);
                ArrayList<Double> stats = statistics(values);

                display(stats, !headerPrinted);
                headerPrinted = true;
            }
        }
    }

    // Helper method to get generator name for display purposes (private accessibility)
    private String genName(int gen) {
        if (gen == UTIL_RANDOM) return "java.util.Random";
        if (gen == MATH_RANDOM) return "Math.random()";
        return "ThreadLocalRandom";
    }

    public static void main(String[] args) {
        // Object instantiation 
        Generator g = new Generator();
        g.execute();
    }
}
