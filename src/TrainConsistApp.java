import java.util.Arrays;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("==================================");

        // UC17 Header
        System.out.println("\nUC17 - Sort Bogie Names using Arrays.sort()");
        System.out.println("---------------------------------------------");

        // Array of bogie names
        String[] bogies = {"Sleeper", "AC Chair", "First Class", "General", "Luxury"};

        // Display original
        System.out.println("\nOriginal Bogie Names:");
        System.out.println(Arrays.toString(bogies));

        // Sort using Arrays.sort()
        Arrays.sort(bogies);

        // Display sorted
        System.out.println("\nSorted Bogie Names (Alphabetical):");
        System.out.println(Arrays.toString(bogies));

        System.out.println("\nUC17 sorting completed...");
    }
}