import java.util.*;
import java.util.stream.*;

public class UC8 {

    static class Bogie {

        String name;
        int capacity;

        Bogie(String name,int capacity){
            this.name=name;
            this.capacity=capacity;
        }
    }

    public static void main(String[] args) {

        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper",72));
        bogies.add(new Bogie("AC Chair",56));
        bogies.add(new Bogie("First Class",80));
        bogies.add(new Bogie("Luxury",100));

        List<Bogie> filtered =
                bogies.stream()
                        .filter(b -> b.capacity > 70)
                        .collect(Collectors.toList());

        System.out.println("High Capacity Bogies:");

        for(Bogie b : filtered) {
            System.out.println(b.name + " " + b.capacity);
        }
    }
}