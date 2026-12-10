//Sum Of N Numbers

import java.util.*;
public class Program53 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of n :");
        int n =sc.nextInt();
        double sum = 0 ;
        double sum1 =0;

        for(int i = 1 ; i <= n ; i++){
            sum = sum + i;
        }
        System.out.println(+sum);

        while( n > 0){
            sum1 = sum1 + n;
            n--;
        }
        System.out.println(+sum1);

    }

}