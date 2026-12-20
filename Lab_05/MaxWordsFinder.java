import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class MaxWordsFinder {

    public static int countWords(String line) {
        if (line.isBlank()) {
            return 0;
        }

        return line.strip().split("\\s+").length;
    }

    public static String findMaxWordsLine(String filePath)
            throws IOException {

        String maxLine = "";
        int maxWords = -1;

        try (BufferedReader reader = new BufferedReader(
                new FileReader(filePath, StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {

                int words = countWords(line);

                if (words > maxWords) {
                    maxWords = words;
                    maxLine = line;
                }
            }
        }

        return maxLine;
    }

    public static void main(String[] args) throws IOException {

        String filePath = "data/input.txt";
        String result = findMaxWordsLine(filePath);

        System.out.println("File: " + filePath);
        System.out.println("Line with maximum number of words:");
        System.out.println(result);
        System.out.println("Word count: " + countWords(result));
    }
}