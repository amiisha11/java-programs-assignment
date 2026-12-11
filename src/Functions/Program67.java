/*Define two methods to print the maximum and the minimum number respectively
among three numbers entered by the user.*/

import java.util.*;
public class Program67 {
    public static void maximum(int a, int b , int c){
        if (a > b && a > c){
            System.out.println("maximum : "+a);
        }else if ( b  > c  ){
            System.out.println("maximum : "+ b);
        }else{
            System.out.println("greatest :" + c);
        }


    }

    public static void minimum(int a ,int b , int c){
        if ( a< b && a < c){
            System.out.println("smallest "+ a);
        }else if ( b < c ){
            System.out.println("smallest "+ b );
        }else{
            System.out.println("smallest "+ c);

        }
    }


    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first number:");
        int a = sc.nextInt();
        System.out.println("enter the second number:");
        int b = sc.nextInt();
        System.out.println("enter the third number :");
        int c = sc.nextInt();

        maximum(a,b,c);
        minimum(a,b,c);

    }
}