import java.util.Scanner;

public class StudentGrades {

    /**
     * Calculates the average of an array of integer scores.
     * Performs input validation and throws appropriate exceptions on invalid data or low averages.
     *
     * @param scores Array of integer scores
     * @return The calculated average as a double
     * @throws IllegalArgumentException if scores array is null, empty, or contains values outside [0, 100]
     * @throws FailedSignificantlyException if the calculated average is strictly less than 40
     */
    public static double calculateAverage(int[] scores) {
        // Validation 1: Null check
        if (scores == null) {
            throw new IllegalArgumentException("Scores array cannot be null.");
        }

        // Validation 2: Empty array check
        if (scores.length == 0) {
            throw new IllegalArgumentException("Scores array cannot be empty.");
        }

        int sum = 0;

        // Validation 3 & Sum calculation: Check range for each score
        for (int score : scores) {
            if (score < 0) {
                throw new IllegalArgumentException("Score cannot be less than 0.");
            }
            if (score > 100) {
                throw new IllegalArgumentException("Score cannot be greater than 100.");
            }
            sum += score;
        }

        double average = (double) sum / scores.length;

        // Validation 4: Custom exception check for low average
        if (average < 40.0) {
            throw new FailedSignificantlyException("Student average is " + average + ", which is a significant failure.");
        }

        return average;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter scores (comma-separated): ");
            String input = scanner.nextLine().trim();

            // Handle empty input string explicitly before attempting split
            if (input.isEmpty()) {
                calculateAverage(new int[0]); // Triggers empty array IllegalArgumentException
                return;
            }

            // Split by comma and parse integers
            String[] tokens = input.split(",");
            int[] scores = new int[tokens.length];

            for (int i = 0; i < tokens.length; i++) {
                // Trim leading/trailing whitespace around each score string
                scores[i] = Integer.parseInt(tokens[i].trim());
            }

            // Calculate average and output result
            double average = calculateAverage(scores);
            System.out.println("Average score: " + average);

        } catch (NumberFormatException e) {
            // Handles non-numeric input when parsing integers
            System.out.println("Invalid input: Please enter a valid number for scores. " + e.getMessage());

        } catch (IllegalArgumentException e) {
            // Handles null, empty, or out-of-range inputs from calculateAverage
            System.out.println("Error: " + e.getMessage());

        } catch (FailedSignificantlyException e) {
            // Handles average score < 40
            System.out.println("Significant Failure: " + e.getMessage());

        } finally {
            // Ensures resources are cleaned up regardless of pass or exception failure
            scanner.close();
            System.out.println("Grade calculation process concluded.");
        }
    }
}
