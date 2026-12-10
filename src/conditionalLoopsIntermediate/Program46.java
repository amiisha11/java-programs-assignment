//calculate commision percentage

import java.util.*;

public class Program46 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter total sales:");
        double sales = sc.nextDouble();

        System.out.println("Enter commission amount:");
        double commission = sc.nextDouble();

        double percentage = (commission / sales) * 100;

        System.out.printf("Commission percentage is %.2f%%", percentage);
    }
}
