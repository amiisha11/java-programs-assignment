//Write a program to print the factorial of a number by defining a method named 'Factorial'.
// Factorial of any number n is represented by n! and is equal to 1 * 2 * 3 * .... * (n-1) *n.

import java.util.*;

public class Program75 {
    public static int factorial(int num) {
        int result = 1;
        for (int i = 1; i <= num; i++) {
            result *= i;
            if (i < num)
                System.out.print(i + " * ");
            else
                System.out.print(i);
        }
        System.out.println(" = " + result);
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of which you want to find factorial:");
        int num = sc.nextInt();

        System.out.print(num + "! = ");
        factorial(num);
    }
}