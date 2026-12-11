//Java Program Vowel Or Consonant

import java.util.*;
public class Program61 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the character you want to classify as consonant or vowel :");
        char character = sc.next().charAt(0);
        character = Character.toLowerCase(character);

        if (character == 'a' || character == 'e' || character == 'i' ||
                character == 'o' || character == 'u') {
            System.out.println("vowel");
        } else {
            System.out.println("consonant");
        }

    }
}