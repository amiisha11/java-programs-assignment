//Volume Of Prism

import jdk.swing.interop.SwingInterOpUtils;

import java.util.*;
public class Program29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the area of the base :");
        float BaseArea = sc.nextFloat();
        System.out.println("enter the height :");
        float height = sc.nextFloat();

        double volume = BaseArea * height ;
        System.out.println("volume of cone is "+volume);


    }
}