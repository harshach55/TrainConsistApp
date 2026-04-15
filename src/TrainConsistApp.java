public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("==================================");

        // UC18 Header
        System.out.println("\nUC18 - Linear Search for Bogie ID");
        System.out.println("----------------------------------");

        // Array of bogie IDs
        String[] bogies = {"BG101", "BG205", "BG309", "BG412", "BG558"};

        // Search key
        String search = "BG309";

        System.out.println("\nAvailable Bogie IDs:");
        for (String b : bogies) {
            System.out.println(b);
        }

        // Linear Search
        boolean found = false;

        for (String b : bogies) {
            if (b.equals(search)) {
                found = true;
                break;
            }
        }

        // Result
        if (found) {
            System.out.println("\nBogie " + search + " found in train consist.");
        } else {
            System.out.println("\nBogie " + search + " NOT found.");
        }

        System.out.println("\nUC18 search completed...");
    }
}