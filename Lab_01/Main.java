
import java.util.Arrays;

public class Main {

    // Обчислення середньої довжини рядків
    public static double averageLength(String[] strings) {
        if (strings.length == 0) {
            return 0;
        }

        int totalLength = 0;

        for (String str : strings) {
            totalLength += str.length();
        }

        return (double) totalLength / strings.length;
    }

    // Пошук рядків, коротших або довших за середню довжину
    public static String[] filterStrings(String[] strings, boolean shorter) {
        double average = averageLength(strings);

        String[] result = new String[strings.length];
        int count = 0;

        for (String str : strings) {
            if ((shorter && str.length() < average)
                    || (!shorter && str.length() > average)) {
                result[count++] = str;
            }
        }

        return Arrays.copyOf(result, count);
    }

    public static void main(String[] args) {

        String[] strings = {
            "Java",
            "Programming",
            "Code",
            "Software",
            "IT",
            "Development"
        };

        System.out.println("Original array: "
                + Arrays.toString(strings));

        System.out.printf("Average length: %.2f%n",
                averageLength(strings));

        System.out.println("Shorter than average: "
                + Arrays.toString(filterStrings(strings, true)));

        System.out.println("Longer than average: "
                + Arrays.toString(filterStrings(strings, false)));
    }
}
