//Area Of Isosceles Triangle

import java.util.*;

public class Program18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the equal sides of triangle :");
        float a = sc.nextFloat();
        System.out.println("enter the base side of triangle :");
        float b = sc.nextFloat();

    //One important thing: the base must satisfy b < 2*a for a valid triangle.

        double area = b/4*Math.sqrt(4*a*a-b*b);

        System.out.println("area of triangle is "+area);

    }
}
