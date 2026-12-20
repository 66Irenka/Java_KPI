import java.io.*;
import java.net.URI;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;

public class HtmlTagCounter {

    public static String loadHtml(String url) throws IOException {

        URLConnection connection = URI.create(url)
                .toURL().openConnection();

        connection.setConnectTimeout(10000);
        connection.setReadTimeout(10000);
        connection.setRequestProperty("User-Agent", "Mozilla/5.0");

        try (Reader reader = new InputStreamReader(
                connection.getInputStream(), StandardCharsets.UTF_8);
             StringWriter writer = new StringWriter()) {

            reader.transferTo(writer);
            return writer.toString();
        }
    }

    public static Map<String, Integer> countTags(String html) {

        Map<String, Integer> tags = new TreeMap<>();

        Pattern pattern = Pattern.compile(
                "<([a-zA-Z][a-zA-Z0-9:-]*)\\b[^>]*>");

        Matcher matcher = pattern.matcher(html);

        while (matcher.find()) {

            String tag = matcher.group(1)
                    .toLowerCase(Locale.ROOT);

            tags.merge(tag, 1, Integer::sum);
        }

        return tags;
    }

    public static void printAlphabetically(
            Map<String, Integer> tags) {

        System.out.println("\nTags in alphabetical order:");

        new TreeMap<>(tags).forEach((tag, count) ->
                System.out.println(tag + ": " + count));
    }

    public static void printByFrequency(
            Map<String, Integer> tags) {

        System.out.println("\nTags by frequency:");

        tags.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey()))
                .forEach(entry -> System.out.println(
                        entry.getKey() + ": " + entry.getValue()));
    }

    public static void main(String[] args) throws IOException {

        String url = "https://example.com";

        System.out.println("URL: " + url);

        String html = loadHtml(url);
        Map<String, Integer> tags = countTags(html);

        System.out.println("Unique tags: " + tags.size());

        int total = tags.values().stream()
                .mapToInt(Integer::intValue).sum();

        System.out.println("Total tags: " + total);

        printAlphabetically(tags);
        printByFrequency(tags);
    }
}