
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class BruteForce {

    public static int countCategory(
            String[] categories, String target, int index) {

        // Base case
        if (index == categories.length) {
            return 0;
        }

        // Recursive case
        int count = 0;

        if (categories[index].equalsIgnoreCase(target)) {
            count = 1;
        }

        return count + countCategory(
                categories, target, index + 1);
    }

    public static Map<String, Integer> analyze(String[] categories) {

        String[] uniqueCategories = {
            "Food Quality",
            "Taste",
            "Cleanliness",
            "Water",
            "Food Variety",
            "Service"
        };

        Map<String, Integer> result = new LinkedHashMap<>();

        for (String category : uniqueCategories) {
            result.put(
                category,
                countCategory(categories, category, 0)
            );
        }

        return result;
    }

    public static void main(String[] args) throws IOException {

        List<String> lines = Files.readAllLines(
            Paths.get("data", "feedback.csv"));

        String[] categories = new String[lines.size() - 1];

        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",", 6);
            categories[i - 1] = parts[2];
        }

        Map<String, Integer> result = analyze(categories);

        System.out.println("MESSVOICE - M2 BRUTE FORCE");

        for (Map.Entry<String, Integer> entry : result.entrySet()) {
            System.out.println(
                entry.getKey() + " : " + entry.getValue());
        }
    }
}
