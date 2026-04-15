import java.util.Arrays;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("==================================");

        // UC19 Header
        System.out.println("\nUC19 - Binary Search for Bogie ID");
        System.out.println("----------------------------------");

        // Array of bogie IDs (unsorted initially)
        String[] bogies = {"BG309", "BG101", "BG558", "BG205", "BG412"};

        // Sort array (required for binary search)
        Arrays.sort(bogies);

        // Display sorted array
        System.out.println("\nSorted Bogie IDs:");
        for (String b : bogies) {
            System.out.println(b);
        }

        // Search key
        String key = "BG205";

        // Binary Search
        int low = 0;
        int high = bogies.length - 1;
        boolean found = false;

        while (low <= high) {
            int mid = (low + high) / 2;

            int result = key.compareTo(bogies[mid]);

            if (result == 0) {
                found = true;
                break;
            } else if (result > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // Result
        if (found) {
            System.out.println("\nBogie " + key + " found using Binary Search.");
        } else {
            System.out.println("\nBogie " + key + " NOT found.");
        }

        System.out.println("\nUC19 search completed...");
    }
}