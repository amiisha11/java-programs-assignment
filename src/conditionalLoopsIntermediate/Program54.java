//Armstrong Number In Java

import java.util.*;
public class Program54 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value you want to check :");
        int n = sc.nextInt();
        int num = n ;
        double givenNum = n ;
        int count = 0;
        while (n >0) {
            n = Math.abs(n);
            if (n == 0) {
                count = 0;
            } else {
                n /= 10;
                count += 1;

            }
        }System.out.println(+count);

double sum = 0;

for(int i = 1 ; i >0 ; i ++){
    int digit = num % 10 ;
    double result = Math.pow(digit , count );
    sum = sum + result;
    num = num / 10 ;
}

if (givenNum == sum){
    System.out.println("given number is armstrong number .");

}else{
    System.out.println("given number is not a armstrong number .");
}

    }}