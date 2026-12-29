import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Efficient {

    public static Map<String, Integer> countComplaints(String[] feedback) {
        Map<String, Integer> result = new HashMap<>();

        for (String complaint : feedback) {
            if (complaint == null) continue; // Skip invalid or blank rows

            result.put(
                complaint,
                result.getOrDefault(complaint, 0) + 1
            );
        }

        return result;
    }

    public static void main(String[] args) throws IOException {
        Path filePath = Paths.get("data/feedback.csv");

        // Check if the file exists before reading
        if (!Files.exists(filePath)) {
            System.out.println("Error: File not found at " + filePath.toAbsolutePath());
            return;
        }

        List<String> records = Files.readAllLines(filePath);

        // Ensure the file has data beyond the header row
        if (records.size() <= 1) {
            System.out.println("No feedback records found in the CSV.");
            return;
        }

        String[] feedback = new String[records.size() - 1];

        for (int i = 1; i < records.size(); i++) {
            String[] parts = records.get(i).split(",", 6);
            // Ensure the row has at least 4 columns
            if (parts.length > 3) {
                feedback[i - 1] = parts[3].replace("\"", "").trim();
            }
        }

        Map<String, Integer> result = countComplaints(feedback);

        System.out.println("MESSVOICE - EFFICIENT HASHING ANALYSIS");

        result.entrySet()
              .stream()
              .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
              .forEach(entry ->
                  System.out.println(
                      entry.getKey() + " : " + entry.getValue()
                  )
              );

        System.out.println("Total unique complaints: " + result.size());
    }
}

