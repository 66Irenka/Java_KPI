
public class ProducerConsumerDemo {

    private static final int BUFFER_CAPACITY = 10;
    private static final int PRODUCER_COUNT = 5;
    private static final int WORKER_COUNT = 2;
    private static final int MESSAGE_COUNT = 100;

    public static void main(String[] args)
            throws InterruptedException {

        RingBuffer<String> firstBuffer =
                new RingBuffer<>(BUFFER_CAPACITY);

        RingBuffer<String> secondBuffer =
                new RingBuffer<>(BUFFER_CAPACITY);

        Producer[] producers = new Producer[PRODUCER_COUNT];

        TransferWorker[] workers =
                new TransferWorker[WORKER_COUNT];

        System.out.println("===== PRODUCER-CONSUMER =====");
        System.out.println("Buffer capacity: " + BUFFER_CAPACITY);
        System.out.println("Producers: " + PRODUCER_COUNT);
        System.out.println("Transfer workers: " + WORKER_COUNT);
        System.out.println("Daemon threads: "
                + (PRODUCER_COUNT + WORKER_COUNT));

        System.out.println("\n===== MESSAGES =====");

        for (int i = 0; i < PRODUCER_COUNT; i++) {

            producers[i] = new Producer(i + 1, firstBuffer);
            producers[i].start();
        }

        for (int i = 0; i < WORKER_COUNT; i++) {

            workers[i] = new TransferWorker(
                    PRODUCER_COUNT + i + 1,
                    firstBuffer,
                    secondBuffer
            );

            workers[i].start();
        }

        int received = 0;

        try {
            for (int i = 1; i <= MESSAGE_COUNT; i++) {

                String message = secondBuffer.take();

                System.out.printf("%03d. %s%n", i, message);

                received++;
            }

        } finally {

            for (Producer producer : producers) {
                producer.interrupt();
            }

            for (TransferWorker worker : workers) {
                worker.interrupt();
            }

            for (Producer producer : producers) {
                producer.join();
            }

            for (TransferWorker worker : workers) {
                worker.join();
            }
        }

        System.out.println("\n===== RESULTS =====");
        System.out.println("Messages received: " + received);
        System.out.println("All workers stopped: true");

        System.out.println("Test result: "
                + (received == MESSAGE_COUNT
                ? "PASSED" : "FAILED"));
    }
}
