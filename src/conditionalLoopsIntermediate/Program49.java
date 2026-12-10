//Calculate Batting Average
import java.util.*;
public class Program49 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int totalRuns = 450;
        int timesOut = 9;

        // Core Logic Formula
        double battingAverage;

        if (timesOut == 0) {
            // If the player has never been out, their average is technically their total runs
            battingAverage = totalRuns;
        } else {
            // Cast totalRuns to double to ensure precision decimal division
            battingAverage = (double) totalRuns / timesOut;
        }

        System.out.printf("Total Runs: %d\n", totalRuns);
        System.out.printf("Dismissals: %d\n", timesOut);
        System.out.printf("Batting Average: %.2f\n", battingAverage);
    }


    }
