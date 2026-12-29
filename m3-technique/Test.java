
import java.util.*;

public class Test {

    public static void main(String[] args) throws Exception {

        String file = "data/feedback.csv";

        List<BruteForce.Complaint> brute =
                BruteForce.getSorted(file);

        List<Efficient.Complaint> efficient =
                Efficient.getSorted(file);

        boolean passed = true;

        if (brute.size() != efficient.size()) {
            passed = false;
        } else {
            for (int i = 0; i < brute.size(); i++) {

                if (!brute.get(i).category.equals(
                        efficient.get(i).category)
                    || brute.get(i).frequency !=
                        efficient.get(i).frequency) {

                    passed = false;
                    break;
                }
            }
        }

        System.out.println("M3 SORTING TEST");
        System.out.println("----------------");

        if (passed) {
            System.out.println("TEST PASSED!");
            System.out.println(
                "Both sorting algorithms give the same output.");
        } else {
            System.out.println("TEST FAILED!");
        }
    }
}
