//Write a program to print the sum of two numbers entered by user by defining your own method.

import java.util.*;
public class Program70 {
    public static void sum(int a , int b){
        System.out.println("sum is "+(a+b));


    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number :");
        int a = sc.nextInt();
        System.out.println("enter second number :");
        int b = sc.nextInt();
        sum(a,b);

    }
}
