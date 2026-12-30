import java.util.*;

public class Test {

    public static void main(String[] args) {

        String[] sampleFeedback = {
            "Food is too spicy",
            "Food quality is poor",
            "Food is too spicy",
            "Water is not clean",
            "Food quality is poor"
        };

        Map<String, Integer> brute = BruteForce.countComplaints(sampleFeedback);
        Map<String, Integer> efficient = Efficient.countComplaints(sampleFeedback);

        System.out.println("MESSVOICE M1 TEST");

        if (brute.equals(efficient)) {
            System.out.println("PASS: Both algorithms match.");
        } else {
            System.out.println("FAIL: Results do not match.");
        }

        System.out.println("\nActual results (Efficient):");
        for (Map.Entry<String, Integer> entry : efficient.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\nExpected results:");
        System.out.println("Food is too spicy : 2");
        System.out.println("Food quality is poor : 2");
        System.out.println("Water is not clean : 1");
    }
}
