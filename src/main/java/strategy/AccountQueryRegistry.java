package strategy;

import java.util.Map;

public class AccountQueryRegistry {

    private static final Map<String, AccountQueryStrategy> strategies = Map.of(
            "SAVINGS", new SelectIndividualAccountStrategy()
    );

    public static AccountQueryStrategy get(String type) {
        return strategies.get(type);
    }
}
