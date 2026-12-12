//Write a program that will ask the user to enter his/her marks (out of 100). Define a method that will display grades according to the marks entered as below:

import java.util.*;
public class Program74 {
    public static void Result(int marks){
        if (marks>= 91){
            System.out.println("AA");
        }else if (marks >= 81){
            System.out.println("AB");
        }else if(marks >= 71){
            System.out.println("BB");
        } else if (marks >=61) {
            System.out.println("BC");
        } else if (marks>= 51) {
            System.out.println("CD");
        } else if (marks >= 41) {
            System.out.println("DD");
        }else {
            System.out.println("fail");
        }
    }
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter you marks :");
        int marks = sc.nextInt();
        Result(marks);


    }
}