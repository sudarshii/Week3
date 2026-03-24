package Workshop;
class Bank {
    int accountNumber;
    double balance;
    String accountHolderName;
    String accountHolderAddress;
}

public class BankAccount {
    int accountNumber;
    double balance;
    String accountHolderName;
    String accountHolderAddress;

    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount();

        acc1.accountNumber = 12345;
        acc1.balance = 5000.75;
        acc1.accountHolderName = "Sudarshi Shrestha";
        acc1.accountHolderAddress = "Ohio, USA";

        System.out.println("Account Number: " + acc1.accountNumber);
        System.out.println("Balance: " + acc1.balance);
        System.out.println("Name: " + acc1.accountHolderName);
        System.out.println("Address: " + acc1.accountHolderAddress);
    }
}