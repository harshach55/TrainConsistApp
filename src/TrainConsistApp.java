import java.util.HashMap;
import java.util.Map;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("==================================");

        // UC6 Header
        System.out.println("\nUC6 - Map Bogie to Capacity (HashMap)");
        System.out.println("--------------------------------------");

        // Create HashMap
        HashMap<String, Integer> capacityMap = new HashMap<>();

        // Insert bogie capacities
        capacityMap.put("First Class", 20);
        capacityMap.put("Cargo", 100);
        capacityMap.put("Sleeper", 72);
        capacityMap.put("AC Chair", 50);

        // Display capacity details
        System.out.println("\nBogie Capacity Details:");
        for (Map.Entry<String, Integer> entry : capacityMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nUC6 bogie-capacity mapping completed...");
    }
}