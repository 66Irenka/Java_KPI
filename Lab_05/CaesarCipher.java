import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class CaesarCipher {

    // Шифрування текстового файлу
    public static void encrypt(String input, String output, char key)
            throws IOException {

        try (Reader reader = new FileReader(input, StandardCharsets.UTF_8);
             Writer writer = new CaesarWriter(
                     new FileWriter(output, StandardCharsets.UTF_8), key)) {

            reader.transferTo(writer);
        }
    }

    // Дешифрування текстового файлу
    public static void decrypt(String input, String output, char key)
            throws IOException {

        try (Reader reader = new CaesarReader(
                     new FileReader(input, StandardCharsets.UTF_8), key);
             Writer writer = new FileWriter(output, StandardCharsets.UTF_8)) {

            reader.transferTo(writer);
        }
    }

    // Демонстрація роботи програми
    public static void main(String[] args) throws IOException {

        String input = "data/input.txt";
        String encrypted = "data/encrypted.txt";
        String decrypted = "data/decrypted.txt";

        char key = 'A';

        encrypt(input, encrypted, key);
        decrypt(encrypted, decrypted, key);

        String originalText = Files.readString(Path.of(input));
        String encryptedText = Files.readString(Path.of(encrypted));
        String decryptedText = Files.readString(Path.of(decrypted));

        System.out.println("Key: " + key);
        System.out.println("Key code: " + (int) key);

        System.out.println("\nOriginal text:");
        System.out.println(originalText);

        System.out.println("\nEncrypted text:");
        System.out.println(encryptedText);

        System.out.println("\nDecrypted text:");
        System.out.println(decryptedText);

        System.out.println("\nTexts match: "
                + originalText.equals(decryptedText));
    }
}