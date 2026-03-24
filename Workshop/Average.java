package Workshop;

public class Average {
	public static void main(String[] args) {
        float[] values = {10.5f, 20.0f, 30.5f, 15.0f};
        float sum = 0;

        for (int i = 0; i < values.length; i++) {
            sum = sum + values[i];
        }
        float average = sum / values.length;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
    }

}
