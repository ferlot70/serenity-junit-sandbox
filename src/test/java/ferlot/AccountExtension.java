package ferlot;

import annotation.WithAccount;
import domain.Account;
import domain.AccountPoolManager;
import domain.AccountRequest;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.api.extension.ExtensionContext.Namespace;

import java.util.HashMap;
import java.util.Map;

public class AccountExtension implements BeforeEachCallback, AfterEachCallback {

    private static final Namespace NS = Namespace.create(AccountExtension.class);

    @Override
    public void beforeEach(ExtensionContext context) {

        WithAccount config = resolveAnnotation(context);

        if (config == null) {
            return; // No account needed
        }

        AccountRequest request = buildRequest(config);
        Account account = AccountPoolManager.acquire(request);

        context.getStore(NS).put("account", account);
        context.getStore(NS).put("request", request);
    }

    @Override
    public void afterEach(ExtensionContext context) {
        Account account = context.getStore(NS).get("account", Account.class);
        AccountRequest request = context.getStore(NS).get("request", AccountRequest.class);

        if (account != null && request != null) {
            AccountPoolManager.release(account, request);
        }
    }

    private WithAccount resolveAnnotation(ExtensionContext context) {

        // 1. Check method
        WithAccount methodAnnotation = context.getRequiredTestMethod()
                .getAnnotation(WithAccount.class);

        if (methodAnnotation != null) {
            return methodAnnotation;
        }

        // 2. Check class
        return context.getRequiredTestClass()
                .getAnnotation(WithAccount.class);
    }

    private AccountRequest buildRequest(WithAccount config) {

        Map<String, String> attrs = new HashMap<>();

        for (String attr : config.attributes()) {
            String[] parts = attr.split("=");
            attrs.put(parts[0], parts[1]);
        }

        return new AccountRequest(
                config.type(),
                attrs,
                config.source()
        );
    }
}
