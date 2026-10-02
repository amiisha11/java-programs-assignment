//Area Of Triangle

import java.util.*;

public class Program16{
    public static void main(String[] args) {
        //herons formula
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the sides of triangle:");
        float side1 = sc.nextFloat();
        float side2 = sc.nextFloat();
        float side3 = sc.nextFloat();

        float s = (side1 + side2 + side3)/2;
        double area = Math.pow(s*(s - side1)*(s - side2)*(s-side3) , 0.5);
        //double s = (side1 + side2 + side3) / 2.0;
        //double area = Math.sqrt(
        //    s * (s - side1) * (s - side2) * (s - side3));
        System.out.println("area of triangle is "+area);

    }
}