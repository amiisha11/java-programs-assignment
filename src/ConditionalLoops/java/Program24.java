//Perimeter Of Parallelogram

import java.util.*;
public class Program24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the adjacent sides of parallelogram :");
        float side1 = sc.nextFloat();
        float side2 = sc.nextFloat();
        double perimeter = 2 *(side1 + side2);
        System.out.println("perimeter of parallelogram is "+perimeter);

    }
}