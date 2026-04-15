import java.util.ArrayList;

public class TrainConsistApp {

    public static void main(String[] args) {

        // Display welcome banner
        System.out.println("==================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("==================================");

        // Create a dynamic list to store train bogies
        ArrayList<String> trainConsist = new ArrayList<>();

        // Display initial system information
        System.out.println("Train initialized successfully...");
        System.out.println("Initial Bogie Count: " + trainConsist.size());
        System.out.println("Current Train Consist: " + trainConsist);
        System.out.println("System ready for operations...");
    }
}