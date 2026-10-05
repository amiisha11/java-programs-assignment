//Volume Of Sphere
import java.util.*;
public class Program31 {
    public static void main(String[] args ) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the radius of sphere :");
        float radius = sc.nextFloat();

        double volume = (4.0 / 3.0) * Math.PI * radius * radius * radius;

        System.out.println("volume of sphere is "+volume);

    }
}