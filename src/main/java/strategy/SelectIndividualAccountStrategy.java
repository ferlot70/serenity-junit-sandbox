package strategy;

import domain.Account;
import domain.AccountRequest;

import java.util.List;

public class SelectIndividualAccountStrategy implements AccountQueryStrategy {

    @Override
    public List<Account> load(AccountRequest request) {
        // SQL For Select Individual Account
        return List.of();
    }
}
