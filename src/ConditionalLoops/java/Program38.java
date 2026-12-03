//Take integer inputs till the user enters 0 and print the sum of all numbers (HINT: while loop)

import java.util.*;

public class Program38 {
    public static void main(String[] args) {
        int num ;
        int sum= 0  ;
        Scanner sc = new Scanner (System. in);
        do {
            System.out.println("enter the numbers :");
            num = sc.nextInt();
            sum = sum + num;}
            while (num != 0) ;
        System.out.println("loop exit");
        System.out.println(" sum is "+sum);
    }

}

