import java.util.HashMap;
import java.util.Map;

public class Bank {

    private final Map<String, Account> accountsByUserId = new HashMap<>();
    private final Map<String, Account> accountsByAccountId = new HashMap<>();

    public Bank() {
        seedAccounts();
    }

    private void seedAccounts() {
        createAccount("ACC1001", "user1", "1111", 5000.00);
        createAccount("ACC1002", "user2", "2222", 2500.00);
        createAccount("ACC1003", "user3", "3333", 1000.00);
    }

    public void createAccount(String accountId, String userId, String pin, double initialBalance) {
        Account account = new Account(accountId, userId, pin, initialBalance);
        accountsByAccountId.put(accountId, account);
        accountsByUserId.put(userId, account);
    }

    public Account authenticate(String userId, String pin) {
        Account account = accountsByUserId.get(userId);
        if (account != null && account.checkPin(pin)) {
            return account;
        }
        return null;
    }

    public Account findAccountById(String accountId) {
        return accountsByAccountId.get(accountId);
    }
}