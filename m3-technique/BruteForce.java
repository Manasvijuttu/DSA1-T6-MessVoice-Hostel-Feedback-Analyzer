
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class BruteForce {

    static class Complaint {
        String category;
        int frequency;

        Complaint(String category, int frequency) {
            this.category = category;
            this.frequency = frequency;
        }
    }

    static List<String> parseCSV(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder value = new StringBuilder();
        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                if (insideQuotes && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {
                    value.append('"');
                    i++;
                } else {
                    insideQuotes = !insideQuotes;
                }
            } else if (c == ',' && !insideQuotes) {
                fields.add(value.toString());
                value.setLength(0);
            } else {
                value.append(c);
            }
        }

        fields.add(value.toString());
        return fields;
    }

    public static List<Complaint> getSorted(String file)
            throws IOException {

        List<String> lines = Files.readAllLines(
                Paths.get(file));

        List<String> categories = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            List<String> fields = parseCSV(lines.get(i));

            if (fields.size() > 2) {
                categories.add(fields.get(2));
            }
        }

        List<Complaint> result = new ArrayList<>();

        // Count frequencies using nested loops
        for (int i = 0; i < categories.size(); i++) {
            String category = categories.get(i);
            boolean alreadyCounted = false;

            for (Complaint c : result) {
                if (c.category.equals(category)) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (!alreadyCounted) {
                int count = 0;

                for (String item : categories) {
                    if (item.equals(category)) {
                        count++;
                    }
                }

                result.add(new Complaint(category, count));
            }
        }

        // Bubble Sort: descending frequency
        for (int i = 0; i < result.size() - 1; i++) {
            for (int j = 0; j < result.size() - i - 1; j++) {

                Complaint a = result.get(j);
                Complaint b = result.get(j + 1);

                if (a.frequency < b.frequency ||
                    (a.frequency == b.frequency &&
                     a.category.compareTo(b.category) > 0)) {

                    result.set(j, b);
                    result.set(j + 1, a);
                }
            }
        }

        return result;
    }

    public static void main(String[] args) throws IOException {

        List<Complaint> result =
                getSorted("data/feedback.csv");

        System.out.println("BRUTE FORCE - BUBBLE SORT");
        System.out.println("------------------------");

        for (Complaint c : result) {
            System.out.println(
                c.category + " : " + c.frequency);
        }
    }
}

