import java.util.Arrays;

public class UC17 {

    public static void sortBogieNames() {

        System.out.println("\n--- UC17: Sort Bogie Names ---");

        String[] bogies = {"Sleeper", "AC Chair", "First Class", "General", "Luxury"};

        System.out.println("Before Sorting: " + Arrays.toString(bogies));

        Arrays.sort(bogies);

        System.out.println("After Sorting: " + Arrays.toString(bogies));
    }
}