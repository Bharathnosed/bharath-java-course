import java.util.Scanner;
import java.text.NumberFormat;

public class RefactorMortgage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int principal = (int) readNumber(scanner, "Principal: ", 1000, 1_000_000);
        float annualIntrest = (float) readNumber(scanner, "Annual Interest Rate: ", 1, 30);
        int years = (int) readNumber(scanner, "Period(Years): ", 1, 30);

        double mortgage = calculateMortgage(principal, annualIntrest, years);
        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgage);
        System.out.println("Mortgage: " + mortgageFormatted);
        scanner.close();


    }

    static double readNumber(Scanner scanner, String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            double number = scanner.nextDouble();
            if (number >= min && number <= max) {
                return number;
            } else {
                System.out.println("Enter the valid number between " + min + " and " + max);
            }

        }
    }

    static double calculateMortgage(int principal, float annualInterest, int years) {
        final byte MONTHS_IN_A_YEAR = 12;
        final byte PERCENT = 100;

        double monthlyInterest = annualInterest / PERCENT / MONTHS_IN_A_YEAR;
        int numberOfPayments = (int) (years * MONTHS_IN_A_YEAR);
        double growthFactor = Math.pow(1 + monthlyInterest ,numberOfPayments);
        double mortgage = principal * (monthlyInterest * growthFactor) / (growthFactor - 1);

        return mortgage;


    }
}
