//Calculate Electricity Bill

import java.util.*;
public class Program42 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        float bill;
        System.out.println("enter the units of electricity used :");
        int units = sc.nextInt();
        if ( units > 100){
            bill = units * 2;
        }
        else if ( units > 200){
            bill = units * 3;
            }
        else{
            bill = units * 5;
        }
        System.out.println("bill is "+bill);



    }
}