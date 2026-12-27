import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int marks1 = readValidMarks(scanner, "Student1");
        char grade1 = getGrade(marks1);

        int marks2 = readValidMarks(scanner, "Student2");
        char grade2 = getGrade(marks2);

        System.out.println();
        System.out.println("Student 1- Marks: " + marks1 + " Grade: " + grade1);
        System.out.println("Student 2- Marks: " + marks2 + " Grade: " + grade2);
        scanner.close();

    }


    static int readValidMarks(Scanner scanner, String studentName) {
        int marks;
        while (true) {
            System.out.print("Enter marks for " + studentName + "(0-100): ");
            marks = scanner.nextInt();
            if (marks >= 0 && marks <= 100) {
                return marks;
            }
            System.out.println("Invalid Marks. Enter a number between 0 and 100.");
        }


    }

    static char getGrade(int marks) {
        if (marks >= 90 && marks <= 100) {
            return 'A';
        } else if (marks >= 75 && marks <= 89) {
            return 'B';
        } else if (marks >= 60 && marks <= 74) {
            return 'C';
        } else if (marks >= 40 && marks <= 59) {
            return 'D';
        } else {
            return 'F';
        }

    }
}


