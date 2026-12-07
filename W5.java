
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

    double getBalance() {
        return this.balance;
    }

    int getId() {
        return this.id;
    }
}

public class W5 {

    static void addBonus(Wallet wallet, double amount) {
        wallet.deposit(amount);
    }

    static void swap(Wallet w1, Wallet w2) {

        Wallet temp = w1;
        w1 = w2;
        w2 = temp;

    }

    public static void main(String[] args) {

        Wallet wallet1 = new Wallet(1000);
        Wallet wallet2 = new Wallet(2000);

        addBonus(wallet1, 500);

        System.out.println("Wallet 1 Balance: " + wallet1.getBalance());
        System.out.println("Wallet 2 Balance: " + wallet2.getBalance());

        swap(wallet1, wallet2);

        System.out.println("After Swap:");

        System.out.println("Wallet 1 ID: " + wallet1.getId());
        System.out.println("Wallet 2 ID: " + wallet2.getId());

    }
}

