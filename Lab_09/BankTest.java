
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class BankTest {

    private static final int ACCOUNT_COUNT = 100;
    private static final int THREAD_COUNT = 3000;

    public static void main(String[] args)
            throws InterruptedException {

        Bank bank = new Bank();
        Account[] accounts = new Account[ACCOUNT_COUNT];

        ThreadLocalRandom random = ThreadLocalRandom.current();

        for (int i = 0; i < ACCOUNT_COUNT; i++) {
            accounts[i] = new Account(
                    i + 1,
                    random.nextInt(1000, 10001)
            );
        }

        long initialTotal = bank.getTotalBalance(accounts);

        AtomicInteger successful = new AtomicInteger();
        AtomicInteger rejected = new AtomicInteger();

        System.out.println("===== BANK TRANSFER TEST =====");
        System.out.println("Accounts: " + ACCOUNT_COUNT);
        System.out.println("Threads: " + THREAD_COUNT);
        System.out.println("Initial total balance: " + initialTotal);

        long startTime = System.nanoTime();

        int batchSize = THREAD_COUNT;

        for (int offset = 0; offset < THREAD_COUNT;
                offset += batchSize) {

            int size = Math.min(batchSize, THREAD_COUNT - offset);
            Thread[] threads = new Thread[size];

            CountDownLatch batchSignal = new CountDownLatch(1);

            for (int i = 0; i < size; i++) {

                threads[i] = new Thread(() -> {

                    try {
                        batchSignal.await();

                        ThreadLocalRandom rnd =
                                ThreadLocalRandom.current();

                        int fromIndex = rnd.nextInt(ACCOUNT_COUNT);
                        int toIndex;

                        do {
                            toIndex = rnd.nextInt(ACCOUNT_COUNT);
                        } while (fromIndex == toIndex);

                        int amount = rnd.nextInt(1, 501);

                        boolean result = bank.transfer(
                                accounts[fromIndex],
                                accounts[toIndex],
                                amount
                        );

                        if (result) {
                            successful.incrementAndGet();
                        } else {
                            rejected.incrementAndGet();
                        }

                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });

                threads[i].start();
            }

            batchSignal.countDown();

            for (Thread thread : threads) {
                thread.join();
            }
        }

        long endTime = System.nanoTime();

        long finalTotal = bank.getTotalBalance(accounts);

        boolean nonNegative = true;

        for (Account account : accounts) {
            if (account.getBalance() < 0) {
                nonNegative = false;
                break;
            }
        }

        System.out.println("\n===== RESULTS =====");

        System.out.println("Successful transfers: "
                + successful.get());

        System.out.println("Rejected transfers: "
                + rejected.get());

        System.out.println("Total transfer attempts: "
                + (successful.get() + rejected.get()));

        System.out.println("Final total balance: "
                + finalTotal);

        System.out.println("Balance difference: "
                + (finalTotal - initialTotal));

        System.out.println("Total balance preserved: "
                + (initialTotal == finalTotal));

        System.out.println("No negative balances: "
                + nonNegative);

        System.out.println("All threads completed: true");

        System.out.printf("Execution time: %.2f ms%n",
                (endTime - startTime) / 1_000_000.0);

        boolean passed = initialTotal == finalTotal
                && nonNegative
                && successful.get() + rejected.get() == THREAD_COUNT;

        System.out.println("\nTest result: "
                + (passed ? "PASSED" : "FAILED"));
    }
}
