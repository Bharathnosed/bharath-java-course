

import java.text.NumberFormat;
import java.util.Scanner;


public class Mortgage {
    public static void main(String[] args) {
        final byte MONTHS_IN_A_YEAR = 12;
        final byte PERCENT = 100;

        Scanner scanner = new Scanner(System.in);
        int principal;
        while (true) {
            System.out.print("Principal: ");
            principal = scanner.nextInt();
            if (principal >= 1000 && principal <= 1_000_000) {
                break;
            }
                System.out.println("The value should be between 1000 to 1M");
        }
        float annualIntrest;
        float monthlyIntrest;
        while (true) {
            System.out.print("Annual Intrest Rate: ");
            annualIntrest = scanner.nextFloat();
            if (annualIntrest > 0 && annualIntrest <= 30) {
                monthlyIntrest = annualIntrest / PERCENT / MONTHS_IN_A_YEAR;
                break;
            }
                System.out.println("The value should be greater than 0 and less than or equals to 30.");
        }
        int years;
        int numberOfPayments = 0;
        while (true) {
            System.out.print("Period (Years): ");
            years = scanner.nextInt();
            if (years >= 1 && years <= 30) {
                numberOfPayments = years * MONTHS_IN_A_YEAR;
                break;
            }
                System.out.println("The period of years should be between 1 and 30.");

        }

            double Mortgage = principal
                    * (monthlyIntrest * Math.pow(1 + monthlyIntrest, numberOfPayments))
                    / (Math.pow(1 + monthlyIntrest, numberOfPayments) - 1);
            String mortgageFormatted = NumberFormat.getCurrencyInstance().format(Mortgage);
            System.out.println("Mortgage: " + mortgageFormatted);

            scanner.close();
        }
    }

