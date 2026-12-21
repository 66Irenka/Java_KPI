import java.lang.reflect.Field;
import java.util.Scanner;
import util.Localization;

public class ReflectionDemo {

    public static void changeString(String original,
                                    String replacement)
            throws ReflectiveOperationException {

        Field valueField = String.class.getDeclaredField("value");
        valueField.setAccessible(true);

        if (valueField.getType() == char[].class) {

            valueField.set(original, replacement.toCharArray());

        } else if (valueField.getType() == byte[].class) {

            byte[] replacementValue =
                    (byte[]) valueField.get(replacement);

            Field coderField =
                    String.class.getDeclaredField("coder");

            coderField.setAccessible(true);

            valueField.set(original, replacementValue.clone());

            coderField.setByte(original,
                    coderField.getByte(replacement));

        } else {
            throw new IllegalStateException(
                    "Unsupported String implementation");
        }

        Field hashField = String.class.getDeclaredField("hash");
        hashField.setAccessible(true);
        hashField.setInt(original, 0);

        try {
            Field hashIsZeroField =
                    String.class.getDeclaredField("hashIsZero");

            hashIsZeroField.setAccessible(true);
            hashIsZeroField.setBoolean(original, false);

        } catch (NoSuchFieldException ignored) {
        }
    }

    public static void run(Scanner scanner)
            throws ReflectiveOperationException {

        System.out.println("\n===== "
                + Localization.get("reflection.title")
                + " =====");

        String literal = "Original literal";

        String originalValue =
                new String(literal.toCharArray());

        System.out.println("\n--- "
                + Localization.get("reflection.literal")
                + " ---");

        try {

            changeString(literal,
                    Localization.get("reflection.literal.original"));

            System.out.println(
                    Localization.get("reflection.before")
                            + ": " + literal);

            changeString(literal,
                    Localization.get("reflection.literal.modified"));

            System.out.println(
                    Localization.get("reflection.after")
                            + ": " + literal);

        } finally {

            changeString(literal, originalValue);
        }

        System.out.println("\n--- "
                + Localization.get("reflection.keyboard")
                + " ---");

        System.out.print(
                Localization.get("reflection.original") + " ");

        String input = scanner.nextLine();

        System.out.print(
                Localization.get("reflection.replacement") + " ");

        String replacement = scanner.nextLine();

        System.out.println(
                Localization.get("reflection.before")
                        + ": " + input);

        changeString(input, replacement);

        System.out.println(
                Localization.get("reflection.after")
                        + ": " + input);
    }

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            run(scanner);

        } catch (ReflectiveOperationException e) {

            System.err.println(
                    Localization.get("reflection.error")
                            + ": " + e.getMessage());
        }
    }
}