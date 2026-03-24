package Workshop;

class Cons {

    int accountNumber;
    double balance;
    String name;

    Cons(int accNo, double bal, String n) {
        accountNumber = accNo;
        balance = bal;
        name = "Sudu";
    }

    void display() {
        System.out.println(accountNumber + " " + name + " " + balance);
    }
}

public class Constructor {
    public static void main(String[] args) {

        Cons acc1 = new Cons(101, 5000, "Ram");
        acc1.display();
    }
}
