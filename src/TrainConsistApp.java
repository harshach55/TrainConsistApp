import java.util.*;

public class TrainConsistApp {

    // GoodsBogie class
    static class GoodsBogie {
        String type;
        String cargo;

        GoodsBogie(String type, String cargo) {
            this.type = type;
            this.cargo = cargo;
        }
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("==================================");

        // UC12 Header
        System.out.println("\nUC12 - Safety Compliance Check for Goods Bogies");
        System.out.println("------------------------------------------------");

        // Create list of goods bogies
        List<GoodsBogie> goods = new ArrayList<>();
        goods.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goods.add(new GoodsBogie("Box", "Coal"));
        goods.add(new GoodsBogie("Cylindrical", "Coal")); // invalid

        // Display input
        System.out.println("\nGoods Bogies in Train:");
        for (GoodsBogie g : goods) {
            System.out.println(g.type + " -> " + g.cargo);
        }

        // Safety rule:
        // Cylindrical → only Petroleum allowed
        boolean isSafe = goods.stream()
                .allMatch(g ->
                        !g.type.equals("Cylindrical") ||
                                g.cargo.equals("Petroleum")
                );

        // Display result
        System.out.println("\nSafety Compliance Status: " + isSafe);

        if (isSafe) {
            System.out.println("Train formation is SAFE");
        } else {
            System.out.println("Train formation is NOT SAFE");
        }

        System.out.println("\nUC12 safety validation completed...");
    }
}