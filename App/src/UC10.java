import java.util.ArrayList;
import java.util.List;

public class UC10 {

    public static void calculateTotalCapacity() {

        System.out.println("\n--- UC10: Total Seating Capacity using reduce() ---");

        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72, "Passenger"));
        bogies.add(new Bogie("AC Chair", 60, "Passenger"));
        bogies.add(new Bogie("First Class", 24, "Passenger"));

        int totalCapacity = bogies.stream()
                .map(b -> b.getCapacity())
                .reduce(0, Integer::sum);

        System.out.println("Total Seating Capacity: " + totalCapacity);
    }
}