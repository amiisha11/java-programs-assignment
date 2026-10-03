//Perimeter Of Equilateral Triangle
import java.util.*;

public class Program23{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the sides of equilateral triangle :");
        float side = sc.nextFloat();
        double perimeter = 3 * side ;
        System.out.println("perimeter of triangle is "+perimeter);
    }
}