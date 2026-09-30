//Take two numbers and print the sum of both.

import java.util.*;

public class Program2{
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter first number:");
        int num1 = sc.nextInt();
        System.out.print("enter second number:");
        int num2 = sc.nextInt();

        int add = num1 + num2;
        System.out.print("addition of " + num1 + " and " + num2 + " is " + add);

    }
}