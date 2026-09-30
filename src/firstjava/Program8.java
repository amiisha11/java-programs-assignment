//Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.

import java.util.*;

public class Program8{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter principal :");
        int Principal = sc.nextInt();
        System.out.println("enter rate of interest :");
        float rate = sc.nextFloat();
        System.out.println("enter time :");
        int time = sc.nextInt();

        float simpleInterest = Principal *  rate * time;
        System.out.println("Simple Interest is :"+simpleInterest);

    }
}