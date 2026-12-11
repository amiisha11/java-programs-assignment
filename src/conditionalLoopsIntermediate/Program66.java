/*Write a program to print the sum of negative numbers,
sum of positive even numbers and the sum of positive odd numbers
 from a list of numbers (N) entered by the user. The list terminates when the user enters a zero
 */

import java.util.*;

public class Program65 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int negativeSum = 0;
        int positiveEvenSum = 0;
        int positiveOddSum = 0;

        System.out.print("Enter a number (0 to stop): ");
        int num = sc.nextInt();          // ← "priming read" (first value before loop)

        while (num != 0) {               // ← sentinel check
            if (num < 0)
                negativeSum += num;
            else if (num % 2 == 0)
                positiveEvenSum += num;
            else
                positiveOddSum += num;

            System.out.print("Enter a number (0 to stop): ");
            num = sc.nextInt();          // ← "next read" (at bottom of loop)
        }

        System.out.println("Sum of negative numbers: " + negativeSum);
        System.out.println("Sum of positive even numbers: " + positiveEvenSum);
        System.out.println("Sum of positive odd numbers: " + positiveOddSum);
    }
}