//Volume Of Cone Java Program

import java.util.*;
public class Program28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the radius of cone :");
        float radius = sc.nextFloat();
        System.out.println("enter the height of cone :");
        float height = sc.nextFloat();

        double volume = (1.0 / 3.0) * Math.PI * radius * radius * height ;
        System.out.println("volume of cone is "+volume);



    }
}