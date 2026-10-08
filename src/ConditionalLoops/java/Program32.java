//Volume Of Pyramid
import java.util.*;
public class Program32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the base area :");
        float area = sc.nextFloat();
        System.out.println("enter the height :");
        float height = sc.nextFloat();

        double volume = (1.0 /3.0) * area * height ;
        System.out.println("volume of pyramid is "+volume);

    }
}