//Perimeter Of Rectangle
import java.util.*;
public class Program25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length and breadth of rectange :");
        float length = sc.nextFloat();
        float breadth = sc.nextFloat();
        double perimeter = 2 * ( length + breadth);
        System.out.println("perimeter of rectangle :" +perimeter);

    }
}