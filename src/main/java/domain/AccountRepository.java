package domain;

import strategy.AccountQueryRegistry;

import java.util.List;

public class AccountRepository {

    public static List<Account> loadAccounts(AccountRequest request) {
        // JDBC query
        // SELECT id, username, password FROM accounts WHERE status='READY'
        /*
        return List.of(
                new Account("1", "user1", "pass", "2343"),
                new Account("2", "user2", "pass", "35453")
        );
         */
        return AccountQueryRegistry
                .get(request.getType())
                .load(request);
    }
}
