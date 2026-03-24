package Workshop;

class Meow {
    private double balance;

    Meow(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
}

class Customer {

    private int customerId;
    private String name;
    private Meow account;

    Customer(int id, String name, Meow acc) {
        this.customerId = id;
        this.name = name;
        this.account = acc;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public Meow getAccount() { return account; }
}

public class Custo {
    public static void main(String[] args) {

        Meow acc1 = new Meow(5000);
        Customer c1 = new Customer(1, "Sanju", acc1);

        System.out.println(c1.getName());
        System.out.println(c1.getAccount().getBalance());
    }
}