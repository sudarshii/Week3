package Workshop;

class Lamp {

    boolean isOn;

    void turnOn() {
        isOn = true;
        System.out.println("Lamp is ON");
    }

    void turnOff() {
        isOn = false;
        System.out.println("Lamp is OFF");
        System.out.println("Light Status: " + isOn);
    }
}

public class Lampy {
    public static void main(String[] args) {
        Lamp lamp = new Lamp();

        lamp.turnOn();
        lamp.turnOff();
    }
}
