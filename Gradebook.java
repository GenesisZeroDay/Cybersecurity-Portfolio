
import java.util.Scanner;

public class Gradebook {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] students = {"John", "Sarah", "Mike"};
        String[] subjects = {"Math", "English", "Science"};

        int[][] grades = new int[3][3];

        for (int i = 0; i < students.length; i++) {
            System.out.println("Enter grades for " + students[i]);

            for (int j = 0; j < subjects.length; j++) {
                System.out.print(subjects[j] + ": ");
                grades[i][j] = input.nextInt();
            }
        }

        System.out.println("\n===== GRADEBOOK =====");

        for (int i = 0; i < students.length; i++) {

            System.out.println("\nStudent: " + students[i]);

            int total = 0;

            for (int j = 0; j < subjects.length; j++) {
                System.out.println(subjects[j] + ": " + grades[i][j]);
                total += grades[i][j];
            }

            double average = total / 3.0;

            System.out.println("Average: " + average);
        }

        input.close();
    }
}
