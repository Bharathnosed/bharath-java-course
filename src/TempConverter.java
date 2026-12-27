import java.util.Scanner;

public class TempConverter {
    public static void main(String[] args) {
        double a = (double) celsiusToFahrenheit(0);
        double b = (double) celsiusToFahrenheit(100);
        double c = (double) fahrenheitToCelsius(32);
        double d = (double) fahrenheitToCelsius(98.6);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);

    }

    static double celsiusToFahrenheit(double celsius) {
        return (double) ((celsius * 9.0 / 5.0) + 32);

    }

    static double fahrenheitToCelsius(double fahrenheit) {
        return (double) ((fahrenheit - 32) * 5.0 / 9.0);

    }
}
