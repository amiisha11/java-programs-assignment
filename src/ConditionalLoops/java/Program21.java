//Area Of Equilateral Triangle

import java.util.*;

public class Program21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the side of triangle :");
        float side = sc.nextFloat();

        double area = (1.73 * side * side)/4 ;
        System.out.println("area of triangle is "+area);

    }
}