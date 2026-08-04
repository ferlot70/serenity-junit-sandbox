package domain;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.*;

public class AccountPool {

    private final BlockingQueue<Account> available;
    private final ConcurrentMap<String, Account> inUse = new ConcurrentHashMap<>();

    public AccountPool(List<Account> accounts) {
        this.available = new LinkedBlockingQueue<>(accounts);
    }

    public Account acquire(Duration timeout) {
        try {
            Account acc = available.poll(timeout.toMillis(), TimeUnit.MILLISECONDS);
            if (acc == null) {
                throw new RuntimeException("No accounts available in pool");
            }
            inUse.put(acc.getNumber(), acc);
            return acc;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while acquiring account", e);
        }
    }

    public void release(Account acc) {
        if (acc == null) return;

        Account removed = inUse.remove(acc.getNumber());
        if (removed != null) {
            available.offer(acc);
        }
    }

    public int availableCount() {
        return available.size();
    }

    public int inUseCount() {
        return inUse.size();
    }
}
