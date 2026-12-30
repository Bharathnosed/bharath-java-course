class Student {
    String name;
    int marks;
}

public class StudentTopper {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Bharath";
        s1.marks = 70;

        Student s2 = new Student();
        s2.name = "Moksha";
        s2.marks = 100;

        Student s3 = new Student();
        s3.name = "Adithya";
        s3.marks = 100;

        Student[] students = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        Student topper = findTopper(students);
        if (topper != null) {
            System.out.println("Name: " + topper.name);
            System.out.println("Marks: " + topper.marks);
        }

    }

    static Student findTopper(Student[] students) {
        if (students == null || students.length == 0) {
            return null;
        }
        Student topper = students[0];
        for (Student s : students) {
            if (s.marks > topper.marks) {
                topper = s;
            }
        }
        return topper;


    }
}
