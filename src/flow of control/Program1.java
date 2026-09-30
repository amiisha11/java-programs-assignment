//Input a year and find whether it is a leap year or not.


import java.util.*;

public class Program1{
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the year:");
        int year = sc.nextInt();

        if (year % 400 == 0 || year % 4 == 0 && year % 100 != 0){
            System.out.print("given year "+year + "is leap year");
        }else{
            System.out.print("not a leap year");
        }

    }
}