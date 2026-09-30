//Take 2 numbers as inputs and find their HCF and LCM.

import java.util.*;

public class Program4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter first number :");
        int num1= sc.nextInt();
        System.out.print("enter second number : ");
        int num2 = sc.nextInt();

        //hcf
        int hcf = 0;
        for(int i = num1; i >= 1 ;i --) {
            if (num1 % i == 0 && num2 % i == 0) {
                hcf = i;
                System.out.println("HCF is "+ hcf);
                break;
            }
        }

        //lcm
        int product = num1 * num2;
        int lcm =  product / hcf;
        System.out.println("LCM is " +lcm);




    }
}