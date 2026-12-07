
class Wallet {

    private double balance;
    private final int id;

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
        this.balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= this.balance) {
            this.balance -= amount;
        }
    }

    double getBalance() {
        return this.balance;
    }

    int getId() {
        return this.id;
    }
}

public class W3{

    public static void main(String[] args) {

        Wallet wallet1 = new Wallet();
        Wallet wallet2 = new Wallet(5000);

        System.out.println("Wallet 1 ID: " + wallet1.getId());
        System.out.println("Wallet 1 Balance: " + wallet1.getBalance());

        System.out.println("Wallet 2 ID: " + wallet2.getId());
        System.out.println("Wallet 2 Balance: " + wallet2.getBalance());
    }
}

