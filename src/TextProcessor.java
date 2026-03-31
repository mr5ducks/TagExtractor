import java.io.*;
import java.util.*;

public class TextProcessor {

    // Load stop words into a Set
    public static Set<String> loadStopWords(File file) throws IOException {
        Set<String> stopWords = new TreeSet<>();
        Scanner in = new Scanner(file);

        while (in.hasNextLine()) {
            String word = in.nextLine().trim().toLowerCase();
            if (!word.isEmpty()) {
                stopWords.add(word);
            }
        }

        in.close();
        return stopWords;
    }

    // Process text file and count word frequencies
    public static Map<String, Integer> processFile(File file, Set<String> stopWords) throws IOException {
        Map<String, Integer> wordMap = new TreeMap<>();
        Scanner in = new Scanner(file);

        while (in.hasNext()) {
            String word = in.next();

            // Remove non-letter characters and normalize
            word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();

            if (!word.isEmpty() && !stopWords.contains(word)) {
                wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
            }
        }

        in.close();
        return wordMap;
    }

    // Convert map to display string
    public static String mapToString(Map<String, Integer> map) {
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            sb.append(entry.getKey())
                    .append(" : ")
                    .append(entry.getValue())
                    .append("\n");
        }

        return sb.toString();
    }

    // Save output to file
    public static void saveToFile(File file, String content) throws IOException {
        PrintWriter out = new PrintWriter(file);
        out.print(content);
        out.close();
    }
}