package Workshop;

class Cat {

    int accountNumber;
    String name;
    double balance;

    Cat() {
        System.out.println("Default Account Created");
    }

    Cat(int accNo, String n) {
        accountNumber = accNo;
        name = n;
    }

    Cat(int accNo, String n, double bal) {
        accountNumber = accNo;
        name = n;
        balance = bal;
    }

    void display() {
        System.out.println(accountNumber + " " + name + " " + balance);
    }
}

public class No13 {
    public static void main(String[] args) {

        Cat a1 = new Cat();
        Cat a2 = new Cat(101, "Ram");
        Cat a3 = new Cat(102, "Shyam", 7000);

        a2.display();
        a3.display();
    }
}