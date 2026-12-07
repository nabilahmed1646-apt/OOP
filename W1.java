
public class W1 {

    static double deposit(double balance, double amount) {
        return balance + amount;
    }

    static double withdraw(double balance, double amount) {
        if (amount <= balance) {
            return balance - amount;
        }

        return balance;
    }

    public static void main(String[] args) {

        double balance_1 = 1000;
        double balance_2 = 2000;

        balance_1 = deposit(balance_1, 500);
        balance_2 = withdraw(balance_2, 300);

        System.out.println("Wallet 1 Balance: " + balance_1);
        System.out.println("Wallet 2 Balance: " + balance_2);
    }
}
