package domain;

public class Account {
    private final String number;
    private final String username;
    private final String password;
    private final String accountId;

    public Account(String number, String username, String password, String accountId) {
        this.number = number;
        this.username = username;
        this.password = password;
        this.accountId = accountId;
    }

    public String getNumber() { return number; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getAccountId() { return accountId; }
}
