import java.util.Scanner;

// Handles the ATM's user interaction: login, menu, and transactions
public class ATM {
    private Bank bank;
    private Scanner scanner;
    private Account currentAccount;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    // Handles login with max 3 attempts
    public boolean login() {
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter User ID: ");
            String userId = scanner.nextLine();
            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine();

            if (bank.accountExists(userId) && bank.getAccount(userId).checkPin(pin)) {
                currentAccount = bank.getAccount(userId);
                System.out.println("\nLogin successful! Welcome, " + userId + ".\n");
                return true;
            } else {
                attempts++;
                System.out.println("Invalid User ID or PIN. Attempts remaining: " + (3 - attempts));
            }
        }
        System.out.println("\nToo many incorrect attempts. Access denied.");
        return false;
    }

    // Displays the main menu and routes to the correct action
    public void showMenu() {
        boolean running = true;
        while (running) {
            System.out.println("----- ATM MAIN MENU -----");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    showTransactionHistory();
                    break;
                case "2":
                    withdraw();
                    break;
                case "3":
                    deposit();
                    break;
                case "4":
                    transfer();
                    break;
                case "5":
                    System.out.println("\nThank you for using the ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.\n");
            }
        }
    }

    private void showTransactionHistory() {
        System.out.println("\n----- TRANSACTION HISTORY -----");
        if (currentAccount.getTransactionHistory().isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : currentAccount.getTransactionHistory()) {
                System.out.println(t);
            }
        }
        System.out.println();
    }

    private void withdraw() {
        System.out.print("\nEnter amount to withdraw: ");
        double amount = Double.parseDouble(scanner.nextLine());

        if (amount <= 0) {
            System.out.println("Invalid amount.\n");
            return;
        }

        boolean success = currentAccount.withdraw(amount);
        if (success) {
            System.out.println("Withdrawal successful. New balance: " + currentAccount.getBalance() + "\n");
        } else {
            System.out.println("Insufficient Funds.\n");
        }
    }

    private void deposit() {
        System.out.print("\nEnter amount to deposit: ");
        double amount = Double.parseDouble(scanner.nextLine());

        if (amount <= 0) {
            System.out.println("Invalid amount.\n");
            return;
        }

        currentAccount.deposit(amount);
        System.out.println("Deposit successful. New balance: " + currentAccount.getBalance() + "\n");
    }

    private void transfer() {
        System.out.print("\nEnter recipient User ID: ");
        String recipientId = scanner.nextLine();

        if (!bank.accountExists(recipientId)) {
            System.out.println("Recipient account does not exist.\n");
            return;
        }

        if (recipientId.equals(currentAccount.getAccountId())) {
            System.out.println("You cannot transfer to your own account.\n");
            return;
        }

        System.out.print("Enter amount to transfer: ");
        double amount = Double.parseDouble(scanner.nextLine());

        if (amount <= 0) {
            System.out.println("Invalid amount.\n");
            return;
        }

        if (amount > currentAccount.getBalance()) {
            System.out.println("Insufficient Funds.\n");
            return;
        }

        Account recipient = bank.getAccount(recipientId);
        currentAccount.recordTransfer(amount, recipientId);
        recipient.recordIncomingTransfer(amount, currentAccount.getAccountId());

        System.out.println("Transfer successful. New balance: " + currentAccount.getBalance() + "\n");
    }
}
