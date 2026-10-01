//To calculate Fibonacci Series up to n numbers.

import java.util.*;

public class Program12{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of terms :");
        int n = sc.nextInt();

        int a = 0;
        int b = 1;
        int c;
        for(int i = 0 ; i <= n ; i ++){
            if (i == 0 ){
                System.out.print(" 0 ");
            }
            if (i == 1){
                System.out.print("1 ");

            }
            c = a +b;
            System.out.print(+c+ " " );
            a = b;
            b = c;

        }

    }
}