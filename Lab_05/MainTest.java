import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.io.IOException;

public class MainTest {

    private static int passed = 0;
    private static int total = 0;

    private static void test(String name, boolean condition) {
        total++;

        if (condition) {
            passed++;
        }

        System.out.println(name + ": "
                + (condition ? "PASSED" : "FAILED"));
    }

    public static void main(String[] args) throws IOException {

        System.out.println("===== TASK 5.1 TESTS =====");

        test("Test 1: Word count",
                MaxWordsFinder.countWords("Java is interesting") == 3);

        test("Test 2: Empty line",
                MaxWordsFinder.countWords("") == 0);

        test("Test 3: Multiple spaces",
                MaxWordsFinder.countWords("Java   is   useful") == 3);

        String maxLine = MaxWordsFinder.findMaxWordsLine(
                "data/input.txt");

        test("Test 4: Maximum words line",
                MaxWordsFinder.countWords(maxLine) == 10);


        System.out.println("\n===== TASK 5.2 TESTS =====");

        Path input = Path.of("data/input.txt");
        Path encrypted = Path.of("data/encrypted.txt");
        Path decrypted = Path.of("data/decrypted.txt");

        CaesarCipher.encrypt(input.toString(),
                encrypted.toString(), 'A');

        CaesarCipher.decrypt(encrypted.toString(),
                decrypted.toString(), 'A');

        String original = Files.readString(input);
        String encoded = Files.readString(encrypted);
        String decoded = Files.readString(decrypted);

        test("Test 5: Encrypted file exists",
                Files.exists(encrypted));

        test("Test 6: Encryption changes text",
                !original.equals(encoded));

        test("Test 7: Decrypted file exists",
                Files.exists(decrypted));

        test("Test 8: Decryption restores text",
                original.equals(decoded));


        System.out.println("\n===== TASK 5.3 TESTS =====");

        String html = "<html><body><p>Hello</p>"
                + "<p>Java</p></body></html>";

        Map<String, Integer> tags =
                HtmlTagCounter.countTags(html);

        test("Test 9: Unique tags",
                tags.size() == 3);

        test("Test 10: Repeated tags",
                tags.getOrDefault("p", 0) == 2);

        test("Test 11: Empty HTML",
                HtmlTagCounter.countTags("").isEmpty());

        test("Test 12: Case insensitive tags",
                HtmlTagCounter.countTags("<P><p>")
                        .getOrDefault("p", 0) == 2);

        System.out.println("\n------------------------------");
        System.out.println("Passed: " + passed + "/" + total);
    }
}