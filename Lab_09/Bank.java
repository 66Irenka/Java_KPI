
public class Bank {

    public boolean transfer(Account from, Account to, int amount) {

        if (from == to || amount <= 0) {
            return false;
        }

        if (from.getId() == to.getId()) {
            throw new IllegalArgumentException(
                    "Account IDs must be unique");
        }

        Account first;
        Account second;

        if (from.getId() < to.getId()) {
            first = from;
            second = to;
        } else {
            first = to;
            second = from;
        }

        first.getLock().lock();

        try {
            second.getLock().lock();

            try {
                if (from.getBalance() < amount) {
                    return false;
                }

                if (to.getBalance() > Integer.MAX_VALUE - amount) {
                    return false;
                }

                if (from.withdraw(amount)) {
                    to.deposit(amount);
                    return true;
                }

                return false;

            } finally {
                second.getLock().unlock();
            }

        } finally {
            first.getLock().unlock();
        }
    }

    public long getTotalBalance(Account[] accounts) {

        long total = 0;

        for (Account account : accounts) {
            total += account.getBalance();
        }

        return total;
    }
}
