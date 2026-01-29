package deekshitha;
import java.util.HashMap;
import java.util.Map;
public class ExamScoring {

    public static void main(String[] args) {
        // 1. Store scores in Map<String, Integer> (subject -> score)
        // Autoboxing occurs automatically when adding int values to the Map
        Map<String, Integer> studentScores = new HashMap<>();
        studentScores.put("Math", 95);   // 95 (int) is autoboxed to Integer(95)
        studentScores.put("Science", 88);
        studentScores.put("History", 76);

        // Display individual scores
        System.out.println("--- Student Scores ---");
        for (Map.Entry<String, Integer> entry : studentScores.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // 2. Calculate average score
        double averageScore = calculateAverage(studentScores);
        System.out.println("\nAverage Score: " + averageScore);
    }

    /**
     * Calculates the average score from a map of scores.
     * Unboxing occurs when Integer objects are used in arithmetic operations.
     */
    public static double calculateAverage(Map<String, Integer> scores) {
        int totalScore = 0;
        for (Integer score : scores.values()) {
            // Unboxing: score (Integer object) is unboxed to int for addition
            totalScore += score;
        }
        return (double) totalScore / scores.size();
    }
}