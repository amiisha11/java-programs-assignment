//Write a program to print the circumference and area of a circle of radius entered by user by defining your own method.

import java.util.*;
public class Program72 {
    public static double area(double radius){
        return Math.PI * radius * radius ;

    }

    public static double circumference(double radius){
        return Math.PI * radius * 2;
    }

    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the radius of circle :");
        double radius = sc.nextDouble();
        double Area = area(radius);
        System.out.println("area of circle is "+Area);
        double Circumference = circumference(radius);
        System.out.println("circumference of circle is "+Circumference);

    }
}