package domain;

import java.util.Map;

public class AccountRequest {

    private final String type;
    private final Map<String, String> attributes;

    public AccountRequest(String type, Map<String, String> attributes, String source) {
        this.type = type;
        this.attributes = attributes;
    }
    public String getType() {
        return type;
    }
    public Map<String, String> getAttributes() {
        return attributes;
    }
}
