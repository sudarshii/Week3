package Workshop;

class Haha {

    private double balance = 5000;

    public double getBalance() {
        return balance;
    }
}

public class Access {
    public static void main(String[] args) {

        Haha acc = new Haha();
        System.out.println("Balance: " + acc.getBalance());
    }
}
