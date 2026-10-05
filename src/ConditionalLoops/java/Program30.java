//Volume Of Cylinder

import java.util.*;
public class Program30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the radius of cylinder :");
        float radius = sc.nextFloat();
        System.out.println("enter the height of cylinder :");
        float height = sc.nextFloat();

        double volume = Math.PI * radius * radius * height ;

        System.out.println("volume of cylinder is "+volume);



    }
}