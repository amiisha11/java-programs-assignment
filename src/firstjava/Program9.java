//Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)

import java.util.*;

public class Program9{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number:");
        int num1 = sc.nextInt();
        System.out.println("enter second number:");
        int num2 = sc.nextInt();
        System.out.println("enter the operator you want to perform:");
        String operator= sc.next();
        if(operator.equals("+")) {
            int add = num1 + num2;
            System.out.println("addition of "+num1 +" and "+num2+ " is "+add ) ;
        }else if(operator.equals("-")) {
            int difference = num1 - num2;
            System.out.println("difference of two "+num1 +" and "+num2+ " is "+difference );
        }else if(operator.equals("*")){
            int product = num1*num2;
            System.out.println("product of "+num1+" and "+num2+" is" +product);
        }else if(operator.equals("/")){
            int divide = num1/num2;
            System.out.println("division of "+num1+ " and " +num2+ " is "+divide);

        }else{
            System.out.println("invalid operator");
            System.out.println("exiting");
        }



        }


    }

