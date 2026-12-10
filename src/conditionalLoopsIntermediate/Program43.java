//Calculate Average Of N Numbers

import java.util.*;
public class Program43{
    public static void main(String args[]) {
        Scanner sc = new Scanner (System.in);
        int sum=0;
        int numbers = 0;
        int count = 0;
        double avg;


        System.out.println("Enter how many numbers:");

        int n = sc.nextInt();

        while (count < n) {
            numbers = sc.nextInt();

            sum = sum + numbers;
            count++;
        }
        if (count > 0){
            avg = (double)sum / count;
            System.out.println("avg is "+avg);
        }else{
            System.out.println("input the numbers .");
        }


    }

        }