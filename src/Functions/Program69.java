/*A person is eligible to vote if his/her age is greater than or equal to 18. Define a method to find out if he/she
 is eligible to vote.*/

import java.util.*;
public class Program69 {
    public static void voter(int age){
        if( age >= 18){
            System.out.println("you are eligible to vote.");
        }else{
            System.out.println("you are not eligible to vote.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age:");
        int age = sc.nextInt();
        voter(age);


    }
}