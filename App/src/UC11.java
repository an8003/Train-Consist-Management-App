import java.util.regex.*;
import java.util.Scanner;

public class UC11 {

    public static void validateInput() {

        System.out.println("\n--- UC11: Train ID & Cargo Code Validation ---");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Train ID: ");
        String trainID = sc.nextLine();

        System.out.print("Enter Cargo Code: ");
        String cargoCode = sc.nextLine();

        String trainRegex = "TRN-\\d{4}";
        String cargoRegex = "PET-[A-Z]{2}";

        Pattern trainPattern = Pattern.compile(trainRegex);
        Pattern cargoPattern = Pattern.compile(cargoRegex);

        Matcher trainMatcher = trainPattern.matcher(trainID);
        Matcher cargoMatcher = cargoPattern.matcher(cargoCode);

        System.out.println(trainMatcher.matches() ? "Valid Train ID ✅" : "Invalid Train ID ❌");
        System.out.println(cargoMatcher.matches() ? "Valid Cargo Code ✅" : "Invalid Cargo Code ❌");
    }
}