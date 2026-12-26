import java.util.Scanner;
public class Prime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = scanner.nextInt();
        if (number <= 1) {
            System.out.println("Invalid number it should be greater than 1.!");
        } else {
            boolean isPrime = true;

            for (int i = 2; i <= number/i; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println("This is prime number: " + number);
            } else {
                System.out.println("This is not a prime number: " + number);
            }
        }
        scanner.close();
    }
}



