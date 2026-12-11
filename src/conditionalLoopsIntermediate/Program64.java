//Sum Of A Digits Of Number

import java.util.*;
public class Program64 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number :");
        int number = sc.nextInt();
        int sum = 0 ;
        int digit = 0 ;


        while(number > 0){
            digit = number % 10;
            sum = sum + digit ;
            number = number / 10;

        }
        System.out.println("sum of all digits of given number is "+sum);

    }
}