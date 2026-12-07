//Factorial Program In Java


import java.util.*;
public class Program41{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int num= 0;
        System.out.println("enter the number of which you want to find factorial :");
        num = sc.nextInt();
        int fact = 1;

        for(int i = num ; i > 0 ; i--){
            fact = fact * i;

        }
        System.out.println("factial of "+num+ "is "+ fact);

    }
}