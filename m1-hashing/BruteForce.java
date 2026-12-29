import java.io.*;
import java.nio.file.*;
import java.util.*;

public class BruteForce {

    public static Map<String, Integer> countComplaints(String[] feedback) {
        Map<String, Integer> result = new LinkedHashMap<>();

        for (int i = 0; i < feedback.length; i++) {
            if (feedback[i] == null) continue; // Skip invalid rows

            boolean alreadyCounted = false;

            for (int k = 0; k < i; k++) {
                if (feedback[i].equals(feedback[k])) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (!alreadyCounted) {
                int count = 0;

                for (int j = 0; j < feedback.length; j++) {
                    if (feedback[i].equals(feedback[j])) {
                        count++;
                    }
                }

                result.put(feedback[i], count);
            }
        }

        return result;
    }

    public static void main(String[] args) throws IOException {
        Path filePath = Paths.get("data/feedback.csv");

        // Check if file exists before reading
        if (!Files.exists(filePath)) {
            System.out.println("Error: File not found at " + filePath.toAbsolutePath());
            return;
        }

        List<String> records = Files.readAllLines(filePath);

        // Ensure the file has more than just the header row
        if (records.size() <= 1) {
            System.out.println("No feedback records found in the CSV.");
            return;
        }

        String[] feedback = new String[records.size() - 1];

        for (int i = 1; i < records.size(); i++) {
            String[] parts = records.get(i).split(",", 6);
            // Check that the row actually has at least 4 columns
            if (parts.length > 3) {
                feedback[i - 1] = parts[3].replace("\"", "").trim();
            }
        }

        Map<String, Integer> result = countComplaints(feedback);

        System.out.println("MESSVOICE - BRUTE FORCE ANALYSIS");

        for (Map.Entry<String, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("Total unique complaints: " + result.size());
    }
}
