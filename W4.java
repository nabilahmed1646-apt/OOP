
class Wallet {

    private double balance;
    private final int id;
    private String lastWithdrawMode = "NONE";

    private static int counter = 1;

    Wallet() {
        this.balance = 0;
        this.id = counter++;
    }

    Wallet(double balance) {
        this.balance = balance;
        this.id = counter++;
    }

    void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            this.lastWithdrawMode = "NORMAL";
        }
    }

    void withdraw(double amount, String mode) {

        if (mode.equals("ATM") || mode.equals("ONLINE")) {

            if (amount > 0 && amount <= this.balance) {
                this.balance -= amount;
                this.lastWithdrawMode = mode;
            }

        }
    }

    double getBalance() {
        return this.balance;
    }

    int getId() {
        return this.id;
    }

    String getLastWithdrawMode() {
        return this.lastWithdrawMode;
    }
}

public class W4 {

    public static void main(String[] args) {

        Wallet wallet = new Wallet(5000);

        wallet.withdraw(500);

        System.out.println("Balance: " + wallet.getBalance());
        System.out.println("Mode: " + wallet.getLastWithdrawMode());

        wallet.withdraw(1000, "ATM");

        System.out.println("Balance: " + wallet.getBalance());
        System.out.println("Mode: " + wallet.getLastWithdrawMode());

        wallet.withdraw(500, "ONLINE");

        System.out.println("Balance: " + wallet.getBalance());
        System.out.println("Mode: " + wallet.getLastWithdrawMode());
    }
}
