import java.util.List;
import java.util.Scanner;

public class ATM {

    private static final int MAX_ATTEMPTS = 3;

    private final Bank bank;
    private final Scanner scanner;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        Account loggedIn = null;
        int attempts = 0;

        System.out.println("========================================");
        System.out.println("        WELCOME TO JAVA ATM BANK        ");
        System.out.println("========================================");
        System.out.println("Demo accounts:");
        System.out.println("  user1 / PIN 1111  (Account ACC1001)");
        System.out.println("  user2 / PIN 2222  (Account ACC1002)");
        System.out.println("  user3 / PIN 3333  (Account ACC1003)");
        System.out.println("========================================");

        while (loggedIn == null) {
            if (attempts >= MAX_ATTEMPTS) {
                System.out.println("Too many incorrect attempts. Access denied. The machine is shutting down.");
                return;
            }
            System.out.print("Enter User ID: ");
            String userId = scanner.next().trim();
            System.out.print("Enter PIN: ");
            String pin = scanner.next().trim();

            Account account = bank.authenticate(userId, pin);
            if (account != null) {
                loggedIn = account;
                System.out.println("Authentication successful. Welcome, " + userId + "!");
            } else {
                attempts++;
                System.out.println("Invalid User ID or PIN. Attempts remaining: " + (MAX_ATTEMPTS - attempts));
            }
        }

        showMenu(loggedIn);
    }

    private void showMenu(Account account) {
        int sessionStartIndex = account.getTransactions().size();
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("========== MAIN MENU ==========");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.println("==============================");
            System.out.printf("Current balance: $%,.2f%n", account.getBalance());
            System.out.print("Choose an option (1-5): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.next().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid option. Please enter a number between 1 and 5.");
                continue;
            }

            switch (choice) {
                case 1 -> showHistory(account, sessionStartIndex);
                case 2 -> handleWithdraw(account);
                case 3 -> handleDeposit(account);
                case 4 -> handleTransfer(account);
                case 5 -> {
                    System.out.println("Thank you for using Java ATM Bank. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please choose a number between 1 and 5.");
            }
        }
    }

    private void showHistory(Account account, int sessionStartIndex) {
        List<Transaction> transactions = account.getTransactions();
        System.out.println();
        System.out.println("========== TRANSACTION HISTORY (this session) ==========");
        if (transactions.size() <= sessionStartIndex) {
            System.out.println("No transactions yet in this session.");
        } else {
            for (int i = sessionStartIndex; i < transactions.size(); i++) {
                System.out.println((i - sessionStartIndex + 1) + ". " + transactions.get(i));
            }
        }
        System.out.println("==========================================================");
    }

    private void handleWithdraw(Account account) {
        double amount = readAmount("Enter amount to withdraw: ");
        if (amount <= 0) {
            System.out.println("Invalid amount. Withdrawal cancelled.");
        } else if (account.withdraw(amount)) {
            System.out.printf("Withdrawal successful. New balance: $%,.2f%n", account.getBalance());
        } else {
            System.out.println("Insufficient Funds.");
        }
    }

    private void handleDeposit(Account account) {
        double amount = readAmount("Enter amount to deposit: ");
        if (amount <= 0) {
            System.out.println("Invalid amount. Deposit cancelled.");
        } else if (account.deposit(amount)) {
            System.out.printf("Deposit successful. New balance: $%,.2f%n", account.getBalance());
        }
    }

    private void handleTransfer(Account account) {
        System.out.print("Enter recipient account ID: ");
        String recipientId = scanner.next().trim();
        Account recipient = bank.findAccountById(recipientId);

        if (recipient == null) {
            System.out.println("Recipient account not found.");
            return;
        }
        if (recipient == account) {
            System.out.println("You cannot transfer to your own account.");
            return;
        }

        double amount = readAmount("Enter amount to transfer: ");
        if (amount <= 0) {
            System.out.println("Invalid amount. Transfer cancelled.");
        } else if (account.transferTo(amount, recipient)) {
            System.out.printf("Transfer successful. New balance: $%,.2f%n", account.getBalance());
        } else {
            System.out.println("Insufficient Funds.");
        }
    }

    private double readAmount(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.next().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}