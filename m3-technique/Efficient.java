
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Efficient {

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

        Map<String, Integer> counts = new HashMap<>();

        for (int i = 1; i < lines.size(); i++) {
            List<String> fields = parseCSV(lines.get(i));

            if (fields.size() > 2) {
                String category = fields.get(2);
                counts.put(category,
                    counts.getOrDefault(category, 0) + 1);
            }
        }

        List<Complaint> result = new ArrayList<>();

        for (Map.Entry<String, Integer> entry
                : counts.entrySet()) {
            result.add(new Complaint(
                entry.getKey(), entry.getValue()));
        }

        mergeSort(result, 0, result.size() - 1);

        return result;
    }

    static boolean comesBefore(Complaint a, Complaint b) {
        if (a.frequency != b.frequency) {
            return a.frequency > b.frequency;
        }

        return a.category.compareTo(b.category) < 0;
    }

    static void mergeSort(List<Complaint> arr,
                          int left, int right) {

        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);

        merge(arr, left, mid, right);
    }

    static void merge(List<Complaint> arr,
                      int left, int mid, int right) {

        List<Complaint> temp = new ArrayList<>();

        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {

            if (comesBefore(arr.get(i), arr.get(j))) {
                temp.add(arr.get(i++));
            } else {
                temp.add(arr.get(j++));
            }
        }

        while (i <= mid) {
            temp.add(arr.get(i++));
        }

        while (j <= right) {
            temp.add(arr.get(j++));
        }

        for (int k = 0; k < temp.size(); k++) {
            arr.set(left + k, temp.get(k));
        }
    }

    public static void main(String[] args) throws IOException {

        List<Complaint> result =
                getSorted("data/feedback.csv");

        System.out.println("EFFICIENT - MERGE SORT");
        System.out.println("---------------------");

        for (Complaint c : result) {
            System.out.println(
                c.category + " : " + c.frequency);
        }
    }
}
