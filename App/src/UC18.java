public class UC18 {

    public static void searchBogie() {

        System.out.println("\n--- UC18: Linear Search ---");

        String[] bogieIDs = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        String searchKey = "BG309";

        for (int i = 0; i < bogieIDs.length; i++) {
            if (bogieIDs[i].equals(searchKey)) {
                System.out.println("Bogie Found at position: " + i);
                return;
            }
        }

        System.out.println("Bogie NOT Found");
    }
}