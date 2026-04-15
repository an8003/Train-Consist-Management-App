import java.util.*;

public class UC12 {

    public static void checkSafety() {

        System.out.println("\n--- UC12: Safety Compliance Check ---");

        List<GoodsBogie> bogies = new ArrayList<>();

        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        bogies.add(new GoodsBogie("Rectangular", "Coal"));
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));

        boolean isSafe = bogies.stream()
                .allMatch(b ->
                        !b.getType().equals("Cylindrical") ||
                                b.getCargo().equals("Petroleum")
                );

        System.out.println(isSafe ? "Train is SAFE ✅" : "Train is UNSAFE ❌");
    }
}