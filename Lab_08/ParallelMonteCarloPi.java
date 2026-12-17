
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.*;

public class ParallelMonteCarloPi {

 private static final long ITERATIONS = 100_000_000L;

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Usage: java ParallelMonteCarloPi <threads>");
            return;
        }

        int threads;

        try {
            threads = Integer.parseInt(args[0]);

            if (threads <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Thread count must be a positive integer.");
            return;
        }

        ExecutorService executor =
                Executors.newFixedThreadPool(threads);

        List<Future<Long>> results = new ArrayList<>();

        long startTime = System.nanoTime();

        try {
            long iterationsPerThread = ITERATIONS / threads;
            long remainder = ITERATIONS % threads;

            for (int i = 0; i < threads; i++) {

                long taskIterations = iterationsPerThread
                        + (i < remainder ? 1 : 0);

                results.add(executor.submit(
                        () -> countInsideCircle(taskIterations)));
            }

            long totalInside = 0;

            for (Future<Long> result : results) {
                totalInside += result.get();
            }

            double pi = 4.0 * totalInside / ITERATIONS;

            double time = (System.nanoTime() - startTime)
                    / 1_000_000.0;

            System.out.printf(Locale.US, "PI is %.5f%n", pi);
            System.out.printf("THREADS %d%n", threads);
            System.out.printf(Locale.US, "ITERATIONS %,d%n", ITERATIONS);
            System.out.printf(Locale.US, "TIME %.2fms%n", time);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Error: Execution interrupted.");

        } catch (ExecutionException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            executor.shutdownNow();
        }
    }

    private static long countInsideCircle(long iterations) {

        long inside = 0;

        ThreadLocalRandom random = ThreadLocalRandom.current();

        for (long i = 0; i < iterations; i++) {

            double x = random.nextDouble();
            double y = random.nextDouble();

            if (x * x + y * y <= 1.0) {
                inside++;
            }
        }

        return inside;
    }
}
