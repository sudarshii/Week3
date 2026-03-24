package Workshop;

class bank {

    double balance;

    // Deposit method
    void depositMoney(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
        System.out.println("Current Balance: " + balance);
    }

    // Withdraw method
    void withdrawMoney(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
        System.out.println("Current Balance: " + balance);
    }
}

public class BankAcc {
    public static void main(String[] args) {

        bank acc = new bank();

        acc.depositMoney(5000);
        acc.withdrawMoney(2000);
    }
}
