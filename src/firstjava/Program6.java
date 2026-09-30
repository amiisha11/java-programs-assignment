//Write a program to print whether a number is even or odd, also take input from the user.

import java.util.*;

public class Program6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int number = sc.nextInt();
        if(number % 2 == 0){
            System.out.println("given number is even.");

        }else{
            System.out.println("givem number is odd.");
        }

    }
}