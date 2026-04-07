import java.util.*;

public class UC6 {

    public static void main(String[] args) {

        Map<String,Integer> capacityMap = new HashMap<>();

        capacityMap.put("Sleeper",72);
        capacityMap.put("AC Chair",56);
        capacityMap.put("First Class",40);

        for(Map.Entry<String,Integer> entry : capacityMap.entrySet()) {

            System.out.println(entry.getKey() +
                    " Capacity: " +
                    entry.getValue());
        }
    }
}