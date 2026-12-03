//Input a number and print all the factors of that number (use loops).

import java.util.*;
public class Program37 {
    public static void main(String[] args) {

        System.out.println("enter a number :");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for(int i = 1 ; i <= num ; i++){
            if (num % i == 0){
                System.out.println(i);
            }
        }

    }

}