import java.util.HashMap;

// Manages all accounts in the bank
public class Bank {
    private HashMap<String, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();
        // Pre-loaded sample accounts for demo purposes
        accounts.put("user1", new Account("user1", "1234", 5000.0));
        accounts.put("user2", new Account("user2", "5678", 3000.0));
    }

    public Account getAccount(String accountId) {
        return accounts.get(accountId);
    }

    public boolean accountExists(String accountId) {
        return accounts.containsKey(accountId);
    }
}