import java.util.Scanner;
public class Practice {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = scanner.nextInt();

        if(num%5==0 && num%3==0) {
            System.out.println("FizzBuzz: "+num);
        }else if(num%5==0) {
            System.out.println("Fizz: "+num);
        }else if(num%3==0) {
            System.out.println("Buzz: "+num);
        }else{
            System.out.println("It is not divisible by either 5 nor 3: "+num);
        }

        scanner.close();
    }
}
