
import java.util.concurrent.locks.ReentrantLock;

public class Account {

    private final int id;
    private int balance;
    private final ReentrantLock lock = new ReentrantLock();

    public Account(int id, int balance) {
        if (balance < 0) {
            throw new IllegalArgumentException(
                    "Balance cannot be negative");
        }

        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public ReentrantLock getLock() {
        return lock;
    }

    public int getBalance() {
        lock.lock();
        try {
            return balance;
        } finally {
            lock.unlock();
        }
    }

    public boolean withdraw(int amount) {
        lock.lock();
        try {
            if (amount <= 0 || amount > balance) {
                return false;
            }

            balance -= amount;
            return true;
        } finally {
            lock.unlock();
        }
    }

    public void deposit(int amount) {
        lock.lock();
        try {
            if (amount <= 0) {
                throw new IllegalArgumentException(
                        "Amount must be positive");
            }

            balance = Math.addExact(balance, amount);
        } finally {
            lock.unlock();
        }
    }
}
