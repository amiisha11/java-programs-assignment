//Calculate CGPA Java Program

import java.util.*;
public class Program50 {
public static void main(String args[]) {


    Scanner sc = new Scanner(System.in);
    System.out.println("enter the semesters you have completed :");
    int n = sc.nextInt();
    double sgpa = 0 ;
    double credit = 0;
    double product;
    double sum= 0;
    double totalcredit = 0 ;

    for(int i = 1 ; i <=n ; i ++){
        System.out.println("enter the sgpa of "+i+":");
        sgpa = sc.nextDouble();
        System.out.println("enter the credit :");
        credit = sc.nextDouble();
        totalcredit = totalcredit+ credit;
        product = sgpa * credit;
        sum = sum + product;
    }
    double cgpa = sum /totalcredit;
    System.out.println("cgpa is "+cgpa);
}}