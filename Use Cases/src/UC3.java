import java.util.*;

public class UC3 {

    public static void main(String[] args) {

        Set<String> bogies = new HashSet<>();

        bogies.add("BG101");
        bogies.add("BG102");
        bogies.add("BG103");
        bogies.add("BG104");

        bogies.add("BG101"); // duplicate
        bogies.add("BG102"); // duplicate

        System.out.println("Unique Bogie IDs:");
        System.out.println(bogies);
    }
}