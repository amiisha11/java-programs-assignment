//Input currency in rupees and output in USD.

import java.util.*;

public class Program11{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the amount in ruppees :");
        int input = sc.nextInt();
        float dollar =  input / 95.96f ;
        System.out.println(+input + " ruppeess equals to "+dollar +"dollar .");


    }
}