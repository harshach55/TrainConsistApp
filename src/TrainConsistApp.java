import java.util.regex.*;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("==================================");

        // UC11 Header
        System.out.println("\nUC11 - Validate Train ID & Cargo Codes");
        System.out.println("---------------------------------------");

        // Sample inputs
        String trainId = "TRN-1234";
        String cargoCode = "PET-AB";

        // Regex patterns
        String trainPattern = "TRN-\\d{4}";
        String cargoPattern = "PET-[A-Z]{2}";

        // Validate Train ID
        boolean isTrainValid = Pattern.matches(trainPattern, trainId);

        // Validate Cargo Code
        boolean isCargoValid = Pattern.matches(cargoPattern, cargoCode);

        // Output results
        System.out.println("\nValidation Results:");
        System.out.println("Train ID Valid: " + isTrainValid);
        System.out.println("Cargo Code Valid: " + isCargoValid);

        System.out.println("\nUC11 validation completed...");
    }
}