public class UC14 {

    public static void testException() {

        System.out.println("\n--- UC14: Handle Invalid Bogie Capacity ---");

        try {
            Bogie b1 = new Bogie("Sleeper", 72, "Passenger");
            System.out.println("Created: " + b1);

            Bogie b2 = new Bogie("AC Chair", -10, "Passenger");
            System.out.println("Created: " + b2);

        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}