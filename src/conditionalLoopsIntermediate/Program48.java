//Calculate Depreciation of Value

import java.util.*;
public class Program48 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        // Input asset details
        System.out.print("Enter the asset's initial purchase cost (INR): ");
        double purchaseCost = scanner.nextDouble();

        System.out.print("Enter the estimated salvage (residual) value (INR): ");
        double salvageValue = scanner.nextDouble();

        System.out.print("Enter the useful life of the asset (in years): ");
        int usefulLife = scanner.nextInt();

        // Validate inputs
        if (usefulLife <= 0) {
            System.out.println("Error: Useful life must be greater than 0 years.");
            return;
        }
        if (purchaseCost < salvageValue) {
            System.out.println("Error: Salvage value cannot be greater than the initial cost.");
            return;
        }

        // Calculate annual depreciation
        double depreciableCost = purchaseCost - salvageValue;
        double annualDepreciation = depreciableCost / usefulLife;

        System.out.println("\n--- Depreciation Schedule ---");
        System.out.printf("Initial Asset Cost: %.2f INR\n", purchaseCost);
        System.out.printf("Annual Depreciation Amount: %.2f INR\n\n", annualDepreciation);

        // Print schedule table header
        System.out.printf("%-10s %-20s %-25s %-15s\n", "Year", "Depreciation", "Accumulated Depr.", "Book Value");
        System.out.println("-------------------------------------------------------------------------");

        double accumulatedDepreciation = 0.0;
        double currentBookValue = purchaseCost;

        // Print initial state (Year 0)
        System.out.printf("%-10d %-20s %-25s %-15.2f\n", 0, "-", "-", currentBookValue);

        // Loop through each year of useful life
        for (int year = 1; year <= usefulLife; year++) {
            accumulatedDepreciation += annualDepreciation;
            currentBookValue -= annualDepreciation;

            System.out.printf("%-10d %-20.2f %-25.2f %-15.2f\n",
                    year, annualDepreciation, accumulatedDepreciation, currentBookValue);
        }


    }
}