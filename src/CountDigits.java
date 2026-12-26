import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = scanner.nextInt();
        int count = 0;
        do {
            num /= 10;
            count++;
        } while (num != 0);
        System.out.println(count);
        scanner.close();
    }
}
