import java.util.*;
import java.util.stream.Collectors;

public class UC9 {

    public static void groupBogies() {

        System.out.println("\n--- UC9: Group Bogies by Type ---");

        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72, "Passenger"));
        bogies.add(new Bogie("AC Chair", 60, "Passenger"));
        bogies.add(new Bogie("First Class", 24, "Passenger"));

        bogies.add(new Bogie("Rectangular", 100, "Goods"));
        bogies.add(new Bogie("Cylindrical", 120, "Goods"));

        Map<String, List<Bogie>> grouped =
                bogies.stream()
                        .collect(Collectors.groupingBy(Bogie::getType));

        for (String type : grouped.keySet()) {
            System.out.println(type + " Bogies:");
            for (Bogie b : grouped.get(type)) {
                System.out.println("  " + b);
            }
        }
    }
}