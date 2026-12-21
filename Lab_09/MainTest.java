
import java.util.concurrent.atomic.AtomicReference;

public class MainTest {

    private static int total = 0;
    private static int passed = 0;

    private static void check(String name, boolean condition) {

        total++;

        if (condition) {
            passed++;
        }

        System.out.println("Test " + total + ": "
                + name + " - "
                + (condition ? "PASSED" : "FAILED"));
    }

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("===== AUTOMATED TESTS =====");

        Bank bank = new Bank();

        Account a = new Account(1, 1000);
        Account b = new Account(2, 500);

        // Task 9.1

        System.out.println("\n--- Bank tests ---");

        check("Successful transfer",
                bank.transfer(a, b, 200));

        check("Correct balances",
                a.getBalance() == 800
                && b.getBalance() == 700);

        check("Total balance preserved",
                bank.getTotalBalance(
                        new Account[]{a, b}) == 1500);

        check("Insufficient funds",
                !bank.transfer(a, b, 2000));

        check("Negative transfer rejected",
                !bank.transfer(a, b, -100));

        check("Zero transfer rejected",
                !bank.transfer(a, b, 0));

        check("Self transfer rejected",
                !bank.transfer(a, a, 100));

        Account c = new Account(3, Integer.MAX_VALUE);

        check("Overflow prevention",
                !bank.transfer(a, c, 100)
                && a.getBalance() == 800
                && c.getBalance() == Integer.MAX_VALUE);

        // Task 9.2

        System.out.println("\n--- Ring buffer tests ---");

        RingBuffer<String> buffer = new RingBuffer<>(3);

        check("New buffer is empty",
                buffer.isEmpty());

        check("Correct buffer capacity",
                buffer.capacity() == 3);

        buffer.put("A");
        buffer.put("B");
        buffer.put("C");

        check("Full buffer detection",
                buffer.isFull());

        check("Correct buffer size",
                buffer.size() == 3);

        check("FIFO order",
                "A".equals(buffer.take()));

        buffer.put("D");

        check("Circular buffer operation",
                "B".equals(buffer.take())
                && "C".equals(buffer.take())
                && "D".equals(buffer.take()));

        check("Buffer empty after reading",
                buffer.isEmpty());

        // Waiting on an empty buffer

        RingBuffer<String> emptyBuffer =
                new RingBuffer<>(1);

        AtomicReference<String> received =
                new AtomicReference<>();

        Thread consumer = new Thread(() -> {
            try {
                received.set(emptyBuffer.take());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.setDaemon(true);
        consumer.start();

        boolean consumerWaiting = waitForWaiting(consumer);

        emptyBuffer.put("Message");

        consumer.join(2000);

        check("Consumer waits on empty buffer",
                consumerWaiting
                && !consumer.isAlive()
                && "Message".equals(received.get()));

        // Waiting on a full buffer

        RingBuffer<String> fullBuffer =
                new RingBuffer<>(1);

        fullBuffer.put("First");

        Thread producer = new Thread(() -> {
            try {
                fullBuffer.put("Second");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.setDaemon(true);
        producer.start();

        boolean producerWaiting = waitForWaiting(producer);

        String first = fullBuffer.take();

        producer.join(2000);

        check("Producer waits on full buffer",
                producerWaiting
                && !producer.isAlive()
                && "First".equals(first)
                && !fullBuffer.isEmpty()
                && "Second".equals(fullBuffer.take()));

        System.out.println("\n===== TEST SUMMARY =====");

        System.out.println("Total tests: " + total);
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + (total - passed));

        System.out.println("Test result: "
                + (passed == total ? "PASSED" : "FAILED"));
    }

    private static boolean waitForWaiting(Thread thread)
            throws InterruptedException {

        long deadline = System.nanoTime()
                + 2_000_000_000L;

        while (System.nanoTime() < deadline) {

            if (thread.getState() == Thread.State.WAITING) {
                return true;
            }

            if (!thread.isAlive()) {
                return false;
            }

            Thread.sleep(1);
        }

        return false;
    }
}
