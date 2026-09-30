//Keep taking numbers as inputs till the user enters ‘x’, after that print sum of all.

import java.util.*;

public class Program5 {
    public static void main(String[] args) {

        int sum = 0;
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("Enter any number or x: ");
            String input = sc.next();

            if (input.equals("x")) {
                break;
            }

            int number = Integer.parseInt(input);
            sum = sum + number;
        }

        System.out.println("Sum = " + sum);
    }
}

//REPEATTTTTTTTTTTTTTTTTTTTTTT