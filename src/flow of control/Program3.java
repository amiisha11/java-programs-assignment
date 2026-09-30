//Take a number as input and print the multiplication table for it.

import java.util.*;

public class Program3{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("enter the number :");
        int number = sc.nextInt();
        System.out.println("multiplication table for "+number );
        int product;
        for ( int i = 1 ; i < 11 ; i ++){
            product = number * i;
            System.out.println(+number+ " * " +i +" is " + product);

        }
    }
}