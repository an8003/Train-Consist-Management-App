public class UC15 {

    public static void assignCargo(String type, String cargo) {

        System.out.println("\nAssigning " + cargo + " to " + type + " bogie...");

        try {
            if (type.equals("Rectangular") && cargo.equals("Petroleum")) {
                throw new CargoSafetyException("Unsafe cargo! Rectangular bogie cannot carry Petroleum");
            }

            System.out.println("Cargo assigned successfully ✅");

        } catch (CargoSafetyException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Operation completed (logged) ✔");
        }
    }

    public static void runDemo() {

        System.out.println("\n--- UC15: Safe Cargo Assignment ---");

        assignCargo("Cylindrical", "Petroleum");
        assignCargo("Rectangular", "Petroleum");
        assignCargo("Rectangular", "Coal");
    }
}