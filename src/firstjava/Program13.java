//To find out whether the given String is Palindrome or not.

import jdk.swing.interop.SwingInterOpUtils;

import java.util.*;
public class Program13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter any string:");
        String S = sc.next();
        String rev ="";
        int quotient = 0;
        for(int i  = S.length() - 1;   i >= 0; i --){
            rev = rev +  S.charAt(i); //IMPORTANTTTTTTT
        }
        System.out.println(rev);
        if(rev.equals(S)){
            System.out.println("is a pallindrome...");
        }else{
            System.out.println("not pallindrome...");
        }

    }
}

