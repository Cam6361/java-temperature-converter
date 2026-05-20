import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double temp;
        double newTemp;
        String unit;

        System.out.print("Enter the temperature: ");
        temp = scanner.nextDouble();

        System.out.print("Convert to Celsius or Fahrenheit? (C/F): ");
        unit = scanner.next();

        if (unit.equalsIgnoreCase("C")) {
            newTemp = (temp - 32) * 5 / 9;
            System.out.printf("Temperature in Celsius: %.2f%n", newTemp);

        } else if (unit.equalsIgnoreCase("F")) {
            newTemp = (temp * 9 / 5) + 32;
            System.out.printf("Temperature in Fahrenheit: %.2f%n", newTemp);

        } else {
            System.out.println("Unknown unit.");
        }

        scanner.close();
    }
}