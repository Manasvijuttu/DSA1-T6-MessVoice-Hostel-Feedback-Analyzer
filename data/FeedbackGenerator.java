
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Random;

public class FeedbackGenerator {

    private static final int TOTAL_RECORDS = 1000;
    private static final long SEED = 12345L;

    private static final String[] categories = {
        "Food Quality",
        "Taste",
        "Cleanliness",
        "Water",
        "Food Variety",
        "Service"
    };

    private static final String[][] feedbackMessages = {
        {
            "Food quality is poor",
            "Food is fresh and good",
            "Food is not properly cooked"
        },
        {
            "Food is too spicy",
            "Food needs more salt",
            "Food tastes good"
        },
        {
            "Dining area is not clean",
            "Tables are clean",
            "Floor needs cleaning"
        },
        {
            "Drinking water is not clean",
            "Water supply is good",
            "Water is not available"
        },
        {
            "More food varieties are needed",
            "Menu is good",
            "Same food is served repeatedly"
        },
        {
            "Service is very slow",
            "Serving is good",
            "Food is served late"
        }
    };

    public static void main(String[] args) {

        Random random = new Random(SEED);

        LocalDate startDate = LocalDate.of(2026, 1, 1);

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get("data", "feedback.csv"))) {

            writer.write("FeedbackID,StudentID,Category,Feedback,Rating,Date");
            writer.newLine();

            for (int i = 1; i <= TOTAL_RECORDS; i++) {

                int categoryIndex = random.nextInt(categories.length);

                String category = categories[categoryIndex];

                String feedback = feedbackMessages[categoryIndex]
                        [random.nextInt(feedbackMessages[categoryIndex].length)];

                int rating = random.nextInt(5) + 1;

                String feedbackID = String.format("F%04d", i);
                String studentID = String.format(
                        "S%03d", random.nextInt(200) + 1);

                LocalDate date = startDate.plusDays(random.nextInt(30));

                writer.write(
                    feedbackID + "," +
                    studentID + "," +
                    category + "," +
                    "\"" + feedback + "\"," +
                    rating + "," +
                    date
                );

                writer.newLine();
            }

            System.out.println("==================================");
            System.out.println(" MESSVOICE DATA GENERATOR");
            System.out.println("==================================");
            System.out.println("Total records: " + TOTAL_RECORDS);
            System.out.println("Random seed: " + SEED);
            System.out.println("Output: data/feedback.csv");
            System.out.println("Data generated successfully!");

        } catch (IOException e) {
            System.out.println("Error generating feedback data.");
            e.printStackTrace();
        }
    }
}
