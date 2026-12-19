
import java.util.Arrays;

public class MainTest {

    private static void test(String name, String[] strings,
                             String[] expectedShorter,
                             String[] expectedLonger) {

        String[] shorter = Main.filterStrings(strings, true);
        String[] longer = Main.filterStrings(strings, false);

        boolean passed =
                Arrays.equals(shorter, expectedShorter)
                && Arrays.equals(longer, expectedLonger);

        System.out.println(name);
        System.out.println("Input: " + Arrays.toString(strings));
        System.out.printf("Average length: %.2f%n",
                Main.averageLength(strings));
        System.out.println("Shorter: " + Arrays.toString(shorter));
        System.out.println("Longer: " + Arrays.toString(longer));
        System.out.println("Result: " + (passed ? "PASSED" : "FAILED"));
        System.out.println("--------------------------------");
    }

    public static void main(String[] args) {

        test("Test 1: Different lengths",
                new String[]{"A", "BB", "CCC", "DDDD", "EEEEE"},
                new String[]{"A", "BB"},
                new String[]{"DDDD", "EEEEE"});

        test("Test 2: Equal lengths",
                new String[]{"Java", "Code", "Test"},
                new String[]{},
                new String[]{});

        test("Test 3: Single string",
                new String[]{"Java"},
                new String[]{},
                new String[]{});

        test("Test 4: Empty array",
                new String[]{},
                new String[]{},
                new String[]{});

        test("Test 5: Empty strings",
                new String[]{"", "Java", ""},
                new String[]{"", ""},
                new String[]{"Java"});
    }
}
