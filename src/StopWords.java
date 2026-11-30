import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Set;
import java.util.TreeSet;

public class StopWords {

    public static Set<String> loadStopWords(String filename) {
        Set<String> stopWords = new TreeSet<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.toLowerCase().replaceAll("[^a-z]", "");

                if (!line.isEmpty()) {
                    stopWords.add(line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading stop words: " + e.getMessage());
        }

        return stopWords;
    }
}
