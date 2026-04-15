import java.util.Arrays;

public class UC19 {

    public static void searchBogie() {

        System.out.println("\n--- UC19: Binary Search ---");

        String[] bogieIDs = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        Arrays.sort(bogieIDs);

        String searchKey = "BG309";

        int left = 0, right = bogieIDs.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;
            int cmp = bogieIDs[mid].compareTo(searchKey);

            if (cmp == 0) {
                System.out.println("Bogie Found at position: " + mid);
                return;
            } else if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println("Bogie NOT Found");
    }
}