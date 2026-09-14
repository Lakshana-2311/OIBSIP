import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Represents a single transaction record
public class Transaction {
    private String type;
    private double amount;
    private double balanceAfter;
    private String timestamp;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        this.timestamp = LocalDateTime.now().format(formatter);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %.2f | Balance After: %.2f",
                timestamp, type, amount, balanceAfter);
    }
}
