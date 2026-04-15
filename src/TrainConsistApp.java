public class TrainConsistApp {

    // Custom Runtime Exception
    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) {
            super(message);
        }
    }

    // GoodsBogie class
    static class GoodsBogie {
        String shape;
        String cargo;

        GoodsBogie(String shape) {
            this.shape = shape;
        }
    }

    // Assignment method
    static void assignCargo(GoodsBogie bogie, String cargo) {
        try {
            // Rule: Rectangular cannot carry Petroleum
            if (bogie.shape.equals("Rectangular") && cargo.equals("Petroleum")) {
                throw new CargoSafetyException("Unsafe cargo assignment!");
            }

            bogie.cargo = cargo;
            System.out.println("Cargo assigned successfully -> " + cargo);

        } catch (CargoSafetyException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Cargo validation completed for " + bogie.shape + " bogie\n");
        }
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("==================================");

        // UC15 Header
        System.out.println("\nUC15 - Safe Cargo Assignment");
        System.out.println("-----------------------------");

        // Valid case
        GoodsBogie b1 = new GoodsBogie("Cylindrical");
        assignCargo(b1, "Petroleum");

        // Invalid case
        GoodsBogie b2 = new GoodsBogie("Rectangular");
        assignCargo(b2, "Petroleum");

        System.out.println("UC15 runtime handling completed...");
    }
}