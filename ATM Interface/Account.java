import java.util.ArrayList;
import java.util.List;

public class Account {

    private final String accountId;
    private final String userId;
    private final String pin;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(String accountId, String userId, String pin, double initialBalance) {
        this.accountId = accountId;
        this.userId = userId;
        this.pin = pin;
        this.balance = initialBalance;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getUserId() {
        return userId;
    }

    public double getBalance() {
        return balance;
    }

    public boolean checkPin(String inputPin) {
        return pin.equals(inputPin);
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, "Cash deposit", balance));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, "Cash withdrawal", balance));
        return true;
    }

    public boolean transferTo(double amount, Account recipient) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        this.balance -= amount;
        recipient.balance += amount;
        this.transactions.add(new Transaction("TRANSFER OUT", amount,
                "To account " + recipient.getAccountId(), this.balance));
        recipient.transactions.add(new Transaction("TRANSFER IN", amount,
                "From account " + this.getAccountId(), recipient.balance));
        return true;
    }
}