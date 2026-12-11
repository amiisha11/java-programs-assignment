//LCM Of Two Numbers

import java.util.*;
public class Program60 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first number :");
        int a = sc.nextInt();
        System.out.println("enter the second number :");
        int b = sc.nextInt();


        for( int i = Math.max(a,b); i > 0 ; i ++){
            if (i % a == 0 && i % b == 0){
                System.out.println("lcm is "+i);
                break;
            }
        }

        }
}