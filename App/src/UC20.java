public class UC20 {

    public static void searchBogie(String[] bogieIDs, String searchKey) {

        System.out.println("\n--- UC20: Safe Search with Validation ---");

        if (bogieIDs == null || bogieIDs.length == 0) {
            throw new IllegalStateException("No bogies available in the train");
        }

        for (int i = 0; i < bogieIDs.length; i++) {
            if (bogieIDs[i].equals(searchKey)) {
                System.out.println("Bogie Found at position: " + i);
                return;
            }
        }

        System.out.println("Bogie NOT Found");
    }

    public static void runDemo() {

        String[] empty = {};

        try {
            searchBogie(empty, "BG101");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        String[] bogies = {"BG101", "BG205", "BG309"};

        searchBogie(bogies, "BG205");
        searchBogie(bogies, "BG999");
    }
}