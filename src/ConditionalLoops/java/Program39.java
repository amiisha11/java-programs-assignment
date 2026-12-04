//Take integer inputs till the user enters 0 and print the largest number from all.

import java.util.*;
public class Program39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int sum;
        int largest;
        int a;
        int b ;
        int num;
        do{
            System.out.println("enter a number :");
            num = sc.nextInt();
            a = num;
            b = a ;
            if (a > b) {
                largest = a;
            }else {
                largest = b ;

                }
            }

            while (num != 0);
        System.out.println("loop exit");
        System.out.println("largest is : "+largest);


    }
}