//Curved Surface Area Of Cylinder

import java.util.*;
public class Program33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //2pieRh
        System.out.println("enter the radius of cylinder :");
        float radius = sc.nextFloat();
        System.out.println("enter the height of cylinder :");
        float height = sc.nextFloat();

        double csa = 2 * Math.PI* radius * height;
        System.out.println("csa of cylinder is "+csa);

    }
}