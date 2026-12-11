//Check Leap Year Or Not

import java.util.*;
public class Program63 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the year you want to check leap or not :");
        Double year = sc.nextDouble();

        if (year % 400 == 0)
            System.out.println("Leap year");
        else if (year % 100 == 0)
            System.out.println("Not a leap year");
        else if (year % 4 == 0)
            System.out.println("Leap year");
        else
            System.out.println("Not a leap year");

    }
}