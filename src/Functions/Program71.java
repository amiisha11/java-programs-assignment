//Define a method that returns the product of two numbers entered by user.

import java.util.*;
public class Program71 {
    public static int product(int a , int b ) {
        return a * b;}
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number :");
        int a = sc.nextInt();
        System.out.println("enter second number :");
        int b = sc.nextInt();
        int ans = product(a,b);
        System.out.println("product is "+ans);

    }
}