//Area Of Rhombus

import java.util.*;

public class Program20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the diagonals of rhombus :");
        float d1 = sc.nextFloat();
        float d2 = sc.nextFloat();

        double area = 0.5 * d1 * d2;
        System.out.println("area of rhombus is " +area);

    }
}