//Fibonacci Series In Java Programs

import java.util.*;
public class Program35 {
    public static void main(String[] args) {
        System.out.println("enter the number of terms :");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int a = 0;
        int b = 1;
        int c = 0;
        System.out.print(a+" ");
        System.out.print(b);
        for (int i = 1 ; i < n ; i ++){
            c = a + b ;
            a = b ;
            b = c;

            System.out.println();

        }


    }
}