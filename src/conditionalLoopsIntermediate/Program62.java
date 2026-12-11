//Perfect Number In Java

import java.util.*;
public class Program62 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number ");
        double num =sc.nextDouble();
        double sum=0;

        for( int i = 1 ; i < num ; i ++){
            if ( num % i == 0 ){
                sum= sum + i;
            }

        }
        if ( num == sum){
            System.out.println("perfect number ");
        }else{
            System.out.println("not a perfect number ");
        }

    }
}