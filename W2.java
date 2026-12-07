
class Wallet {

    private double balance;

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
}

public class W2 {

    public static void main(String[] args) {

        Wallet wallet1 = new Wallet();
        Wallet wallet2 = new Wallet();

        wallet1.deposit(1000);
        wallet2.deposit(2000);

        wallet1.withdraw(200);
        wallet2.withdraw(500);

        System.out.println("Wallet 1: " + wallet1.getBalance());
        System.out.println("Wallet 2: " + wallet2.getBalance());
    }
}
