//Compound Interest Java Program

import java.util.*;
public class Program51 {
public static void main(String args[] ){
    Scanner sc = new Scanner(System.in);

    System.out.println("enter the principal :");
    double p = sc.nextDouble();

    System.out.print("Enter annual interest rate (%): ");
    double r = sc.nextDouble() / 100.0;

    System.out.println("enter the time in years :");
    double t = sc.nextDouble();

    System.out.print("Enter compounding frequency (times/year): ");
    int n = sc.nextInt();

    double amount = p * Math.pow(1 + r / n, n * t);
    double ci = amount - p;

    System.out.printf("Amount: %.2f%n", amount);
    System.out.printf("Compound Interest: %.2f%n", ci);


    }
}