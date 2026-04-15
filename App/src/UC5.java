import java.util.*;

public class UC5 {

    public static void main(String[] args) {

        Set<String> formation = new LinkedHashSet<>();

        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("Cargo");
        formation.add("Guard");

        formation.add("Sleeper"); // duplicate

        System.out.println("Train Formation:");
        System.out.println(formation);
    }
}