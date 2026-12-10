//Find Ncr & Npr

import java.util.*;

public class Program55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.print("Enter r: ");
        int r = sc.nextInt();

        // nPr = n × (n-1) × (n-2) × ... × (n-r+1)
        long npr = 1;
        for (int i = 0; i < r; i++)
            npr *= (n - i);

        // nCr = nPr / r!
        long rFact = 1;
        for (int i = 2; i <= r; i++)
            rFact *= i;

        long ncr = npr / rFact;

        System.out.println("nCr = " + ncr);
        System.out.println("nPr = " + npr);
    }
}