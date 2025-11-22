import java.util.Scanner;

class BankAccount {
    private double balance = 0;

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class EncapsulationAccount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount();

        double depositAmount = scanner.nextDouble();
        account.deposit(depositAmount);

        System.out.println("Current Balance: " + account.getBalance());
        scanner.close();
    }
}