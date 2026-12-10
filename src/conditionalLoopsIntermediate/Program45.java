//Calculate Distance Between Two Points

import java.util.*;
public class Program45 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the points of x coordinate :");
        double x1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        System.out.println("enter the points of y coordinate :");
        double y1 = sc.nextDouble();
        double y2 = sc.nextDouble();

        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));

        System.out.println("distance between two points is "+distance );

    }
}