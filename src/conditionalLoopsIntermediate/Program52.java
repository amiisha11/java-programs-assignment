//Calculate Average Marks

import java.util.*;
public class Program52 {
public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n;
    double sum = 0, avg;

    // --- Using for loop with condition ---
    System.out.println("--- For Loop ---");
    System.out.print("Enter number of subjects: ");
    n = sc.nextInt();

    if (n <= 0) {
        System.out.println("Invalid input.");
        return;
    }

    for (int i = 1; i <= n; i++) {
        double marks;
        System.out.print("Enter marks for subject " + i + ": ");
        marks = sc.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Enter 0-100.");
            i--; // re-ask
            continue;
        }
        sum += marks;
    }
    avg = sum / n;
    System.out.printf("Average: %.2f%n", avg);

    // --- Using while loop ---
    System.out.println("\n--- While Loop ---");
    System.out.print("Enter number of subjects: ");
    n = sc.nextInt();
    sum = 0;
    int count = 0;

    while (count < n) {
        double marks;
        System.out.print("Enter marks: ");
        marks = sc.nextDouble();

        if (marks >= 0 && marks <= 100) {
            sum += marks;
            count++;
        } else {
            System.out.println("Out of range (0-100). Try again.");
        }
    }
    avg = sum / n;
    System.out.printf("Average: %.2f%n", avg);

    // --- Using do-while loop ---
    System.out.println("\n--- Do-While Loop ---");
    sum = 0;
    count = 0;
    System.out.print("Enter number of subjects: ");
    n = sc.nextInt();

    do {
        double marks;
        System.out.print("Enter marks: ");
        marks = sc.nextDouble();

        if (marks >= 0 && marks <= 100) {
            sum += marks;
            count++;
        } else {
            System.out.println("Out of range (0-100). Try again.");
        }
    } while (count < n);

    avg = sum / n;
    System.out.printf("Average: %.2f%n", avg);

    // --- Result using if-else ---
    if (avg >= 90)
        System.out.println("Grade: A+");
    else if (avg >= 75)
        System.out.println("Grade: A");
    else if (avg >= 60)
        System.out.println("Grade: B");
    else if (avg >= 40)
        System.out.println("Grade: C");
    else
        System.out.println("Grade: Fail");

    sc.close();

    }
}