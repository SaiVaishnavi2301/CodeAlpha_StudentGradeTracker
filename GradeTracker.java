import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class GradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Input student details
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            String name = sc.next();
            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            students.add(new Student(name, marks));
        }

        // Calculate average, highest, lowest
        int total = 0, highest = Integer.MIN_VALUE, lowest = Integer.MAX_VALUE;
        String highName = "", lowName = "";

        for (Student s : students) {
            total += s.marks;
            if (s.marks > highest) {
                highest = s.marks;
                highName = s.name;
            }
            if (s.marks < lowest) {
                lowest = s.marks;
                lowName = s.name;
            }
        }

        double average = (double) total / n;

        // Display results
        System.out.println("\n--- Student Report ---");
        for (Student s : students) {
            System.out.println(s.name + " : " + s.marks);
        }
        System.out.println("Average Score: " + average);
        System.out.println("Highest Score: " + highest + " by " + highName);
        System.out.println("Lowest Score: " + lowest + " by " + lowName);

        sc.close();
    }
}