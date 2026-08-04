package strategy;

import domain.Account;
import domain.AccountRequest;

import java.util.List;

public interface AccountQueryStrategy {
    List<Account> load(AccountRequest request);
}
