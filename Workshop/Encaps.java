package Workshop;

class Address {

    private String street;
    private String city;
    private String zipCode;

    void setStreet(String s) { street = s; }
    void setCity(String c) { city = c; }
    void setZipCode(String z) { zipCode = z; }

    String getStreet() { return street; }
    String getCity() { return city; }
    String getZipCode() { return zipCode; }
}

public class Encaps {
    public static void main(String[] args) {

        Address addr = new Address();

        addr.setStreet("Vedetar");
        addr.setCity("Dharan");
        addr.setZipCode("7430");

        System.out.println(addr.getStreet());
        System.out.println(addr.getCity());
        System.out.println(addr.getZipCode());
    }
}
