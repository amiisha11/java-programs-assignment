//To find Armstrong Number between two given number.

import java.util.*;

public class Program14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number to be checked: ");
        String input = sc.next();
        int count = input.length();
        int number = Integer.parseInt(input);
        int n = 0 ;
        int sum = 0;
        int product ;
        int num = number;
        while(number > 0){
            n = number % 10 ;
            product = (int) Math.pow(n , count);
            sum = sum + product;
            number = number / 10;
        }
        System.out.println(sum);
        if (sum == num){
            System.out.println("armsstrong number...");
        }else{
            System.out.println("not an armstrong number...");
        }
    }
}