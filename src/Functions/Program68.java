//Define a program to find out whether a given number is even or odd.

import java.util.*;
public class Program68 {
    public static void finder(int num){
        if(  num % 2 == 0){
            System.out.println("given number is even.");
        }else{
            System.out.println("given number is odd");
        }
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number :");
        int num = sc.nextInt();
        finder(num);


    }
}