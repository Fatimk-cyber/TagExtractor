
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class TagExtractor {

    public static Map<String, Integer> extractTags(
            String filename, Set<String> stopWords) {

        Map<String, Integer> tags = new TreeMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] words = line.toLowerCase().split("\\s+");

                for (String word : words) {
                    word = word.replaceAll("[^a-z]", "");

                    if (!word.isEmpty() && !stopWords.contains(word)) {
                        tags.put(word, tags.getOrDefault(word, 0) + 1);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading literature file: " + e.getMessage());
        }

        return tags;
    }
}
