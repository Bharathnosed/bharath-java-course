import java.util.Scanner;
public class Multiplication {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = scanner.nextInt();
        for(int i=1; i<=10 ;i++){
            if(num ==0){
                System.out.println("Enter the valid number greater than 0.");
                break;
            }else{
                System.out.println(num + "X" + i + "="+(num*i));
            }

        }

        scanner.close();
    }
}
