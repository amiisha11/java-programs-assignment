//Reverse A String In Java
import java.util.*;
public class Program56 {
    public static void main(String args[]) {
        Scanner sc = new Scanner( System.in);
        System.out.println("enter the string you want to reverse :");
        String name = sc.nextLine();

        for (int i = name.length() - 1; i >= 0; i--) {
            System.out.print(name.charAt(i));
        }
        System.out.println();
    }
}



