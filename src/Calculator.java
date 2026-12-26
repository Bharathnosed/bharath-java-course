import java.util.Scanner;
public class Calculator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number1: ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter the number2: ");
        double num2 = scanner.nextDouble();
        System.out.print("Enter any operator +,-,*,/ : ");
        char op = scanner.next().charAt(0);

        switch (op) {
            case '+':
                System.out.printf("%.2f%n",num1+num2);
                break;
            case '-':
                System.out.printf("%.2f%n",num1-num2);
                break;
            case '*':
                System.out.printf("%.2f%n",num1*num2);
                break;
            case '/':
                if (num2==0){
                    System.out.println("Error:cannot divide by zero.");
                }else{
                    System.out.printf("%.2f%n",num1 / num2);
                }
                break;

            default:
                System.out.println("Invalid values");
                break;
        }
        scanner.close();
    }

}
