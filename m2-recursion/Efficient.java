
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Efficient {

    public static void countRecursively(
            String[] categories,
            int index,
            Map<String, Integer> result) {

        // Base case
        if (index == categories.length) {
            return;
        }

        // Process current category
        String category = categories[index];

        result.put(
            category,
            result.getOrDefault(category, 0) + 1
        );

        // Recursive call
        countRecursively(categories, index + 1, result);
    }

    public static Map<String, Integer> analyze(String[] categories) {

        Map<String, Integer> result = new LinkedHashMap<>();

        countRecursively(categories, 0, result);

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

        System.out.println("MESSVOICE - M2 EFFICIENT RECURSION");

        for (Map.Entry<String, Integer> entry : result.entrySet()) {
            System.out.println(
                entry.getKey() + " : " + entry.getValue());
        }
    }
}
