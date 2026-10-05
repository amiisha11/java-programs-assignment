//Perimeter Of Rhombus

import java.util.*;
public class Programm27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the diagonals of rhombus :");
        float diagonal1 = sc.nextFloat();
        float diagonal2 = sc.nextFloat();

        double perimeter = 2 *Math.sqrt(diagonal1 * diagonal1 + diagonal2 * diagonal2 );
        System.out.println("perimeter of rhombus is "+perimeter);

    }
}