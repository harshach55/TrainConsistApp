public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("==================================");

        // UC20 Header
        System.out.println("\nUC20 - Exception Handling During Search");
        System.out.println("----------------------------------------");

        // Empty array (simulate no bogies)
        String[] bogies = {};

        // Search key
        String key = "BG101";

        try {
            // Validation
            if (bogies.length == 0) {
                throw new IllegalStateException("No bogies available in train. Cannot perform search.");
            }

            // (Search logic would go here — skipped since empty)

        } catch (IllegalStateException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\nUC20 execution completed...");
    }
}