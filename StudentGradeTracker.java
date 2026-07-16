import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Student Grade Tracker ===");
        System.out.print("How many students? ");
        int numStudents = sc.nextInt();
        
        String[] names = new String[numStudents];
        int[] grades = new int[numStudents];
        
        // Input
        for (int i = 0; i < numStudents; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            names[i] = sc.next();
            System.out.print("Enter grade for " + names[i] + ": ");
            grades[i] = sc.nextInt();
        }
        
        // Calculate
        int total = 0, highest = grades[0], lowest = grades[0];
        int highIndex = 0, lowIndex = 0;
        
        for (int i = 0; i < numStudents; i++) {
            total += grades[i];
            if (grades[i] > highest) {
                highest = grades[i];
                highIndex = i;
            }
            if (grades[i] < lowest) {
                lowest = grades[i];
                lowIndex = i;
            }
        }
        
        double average = (double) total / numStudents;
        
        // Report
        System.out.println("\n=== Grade Report ===");
        for (int i = 0; i < numStudents; i++) {
            System.out.println(names[i] + ": " + grades[i]);
        }
        System.out.println("\nAverage Grade: " + average);
        System.out.println("Highest Grade: " + highest + " by " + names[highIndex]);
        System.out.println("Lowest Grade: " + lowest + " by " + names[lowIndex]);
        
        sc.close();
    }
}