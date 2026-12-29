
import java.util.*;

public class Test {

    public static void main(String[] args) {

        String[] sampleCategories = {
            "Food Quality",
            "Taste",
            "Food Quality",
            "Water",
            "Taste",
            "Cleanliness"
        };

        Map<String, Integer> brute =
            BruteForce.analyze(sampleCategories);

        Map<String, Integer> efficient =
            Efficient.analyze(sampleCategories);

        System.out.println("MESSVOICE - M2 TEST");

        if (brute.equals(efficient)) {
            System.out.println("PASS: Both approaches match.");
        } else {
            System.out.println("FAIL: Results do not match.");
        }

        System.out.println("\nCategory-wise results:");

        for (Map.Entry<String, Integer> entry : efficient.entrySet()) {
            System.out.println(
                entry.getKey() + " : " + entry.getValue());
        }
    }
}
