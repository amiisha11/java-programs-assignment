//Find if a number is palindrome or not
import java.util.*;
public class Program57 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value you want to check pallindrome or not :");
        String value = sc.nextLine();
        String result ="";
        for( int i = value.length()- 1 ; i >= 0 ; i --){
            result = result + value.charAt(i);
        }
        if( result.equals(value)){
            System.out.println("pallindrome");
        }else{
            System.out.println("not pallindrome");
        }


    }
}