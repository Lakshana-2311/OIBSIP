import java.util.ArrayList;

// Represents a single bank account with balance and transaction history
public class Account {
    private String accountId;
    private String pin;
    private double balance;
    private ArrayList<Transaction> transactionHistory;

    public Account(String accountId, String pin, double balance) {
        this.accountId = accountId;
        this.pin = pin;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
    }

    public String getAccountId() {
        return accountId;
    }

    public boolean checkPin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add(new Transaction("Deposit", amount, balance));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false; // Insufficient funds
        }
        balance -= amount;
        transactionHistory.add(new Transaction("Withdraw", amount, balance));
        return true;
    }

    public void recordTransfer(double amount, String toAccountId) {
        balance -= amount;
        transactionHistory.add(new Transaction("Transfer to " + toAccountId, amount, balance));
    }

    public void recordIncomingTransfer(double amount, String fromAccountId) {
        balance += amount;
        transactionHistory.add(new Transaction("Transfer from " + fromAccountId, amount, balance));
    }

    public ArrayList<Transaction> getTransactionHistory() {
        return transactionHistory;
    }
}