import java.util.*;

class FahrenheitToCelsius {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter temperature in Fahrenheit: ");
        float F = sc.nextFloat();

        float C = (F - 32) * 5 / 9;

        System.out.println("Temperature in Fahrenheit = " + F);
        System.out.println("Temperature in Celsius = " + C);
    }
}

