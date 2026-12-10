//Calculate Discount Of Product

import java.util.*;
public class Program44 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the product cost :");
        double cost = sc.nextDouble();
        double discount;
        double final_prize;
        if ( cost > 200){
            discount = cost * 0.05;
            final_prize = cost - discount;
            System.out.println("final prize of item after discount is "+final_prize);
        }

    }
}