// Entry point of the ATM Interface application
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        ATM atm = new ATM(bank);

        System.out.println("===== WELCOME TO JAVA ATM =====\n");
        System.out.println("Demo accounts: user1/1234 (balance 5000) or user2/5678 (balance 3000)\n");

        boolean loggedIn = atm.login();

        if (loggedIn) {
            atm.showMenu();
        }
    }
}