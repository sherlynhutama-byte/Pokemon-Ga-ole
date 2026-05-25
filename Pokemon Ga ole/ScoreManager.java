import java.io.*;
import java.util.*;

public class ScoreManager {
    private static final String FILE = "top_scores.txt";

    public static void saveScore(String name, int score) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(name + "," + score);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error writing score.");
        }
    }

    public static void showTopScores() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            List<String> scores = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                scores.add(line);
            }
            scores.sort((a, b) -> Integer.parseInt(b.split(",")[1]) - Integer.parseInt(a.split(",")[1]));

            System.out.println("Top 5 Scores:");
            for (int i = 0; i < Math.min(5, scores.size()); i++) {
                String[] parts = scores.get(i).split(",");
                System.out.println((i + 1) + ". " + parts[0] + ": " + parts[1]);
            }
        } catch (IOException e) {
            System.out.println("No scores available.");
        }
    }
}
