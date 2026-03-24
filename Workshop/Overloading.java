package Workshop;

class Box {

    double width, height, depth;

    Box(double length) {
        width = height = depth = length;
    }

    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    Box() {
        width = 10;
        height = 8;
        depth = 12;
    }

    void getVolume() {
        double volume = width * height * depth;
        System.out.println("Volume = " + volume);
    }
}

public class Overloading {
    public static void main(String[] args) {

        Box cube = new Box(5);
        cube.getVolume();

        Box cuboid = new Box(4, 5, 6);
        cuboid.getVolume();

        Box defaultBox = new Box();
        defaultBox.getVolume();
    }
}