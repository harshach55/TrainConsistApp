import java.util.HashSet;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("==================================");

        // UC3 Header
        System.out.println("\nUC3 - Track Unique Bogie IDs");
        System.out.println("-----------------------------");

        // Create HashSet for bogie IDs
        HashSet<String> bogies = new HashSet<>();

        // Add bogie IDs (with duplicates intentionally)
        bogies.add("BG101");
        bogies.add("BG102");
        bogies.add("BG103");
        bogies.add("BG101"); // duplicate
        bogies.add("BG102"); // duplicate
        bogies.add("BG104");

        // Display result
        System.out.println("\nBogie IDs After Insertion:");
        System.out.println(bogies);

        System.out.println("\nNote:");
        System.out.println("Duplicates are automatically ignored by HashSet.");

        System.out.println("\nUC3 uniqueness validation completed...");
    }
}