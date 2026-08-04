package domain;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class AccountPoolManager {

    private static final Map<String, AccountPool> pools = new ConcurrentHashMap<>();

    public static Account acquire(AccountRequest request) {
        String key = buildKey(request);

        AccountPool pool = pools.computeIfAbsent(key, k -> {
            List<Account> accounts = AccountRepository.loadAccounts(request);
            return new AccountPool(accounts);
        });

        return pool.acquire(Duration.ofSeconds(10));
    }

    public static void release(Account account, AccountRequest request) {
        String key = buildKey(request);
        AccountPool pool = pools.get(key);

        if (pool != null) {
            pool.release(account);
        }
    }

    private static String buildKey(AccountRequest request) {
        return request.getType() + request.getAttributes().toString();
    }
}
