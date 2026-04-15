import java.util.*;

public class UC2 {

    public static void main(String[] args) {

        List<String> passengerBogies = new ArrayList<>();

        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("After Adding Bogies:");
        System.out.println(passengerBogies);

        passengerBogies.remove("AC Chair");

        System.out.println("After Removing AC Chair:");
        System.out.println(passengerBogies);

        System.out.println("Contains Sleeper? " + passengerBogies.contains("Sleeper"));

        System.out.println("Final Passenger Bogies:");
        System.out.println(passengerBogies);
    }
}