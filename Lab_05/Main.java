import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== LABORATORY WORK 5 =====");
            System.out.println("1. Find line with maximum words");
            System.out.println("2. Caesar encryption and decryption");
            System.out.println("3. HTML tag counter");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {

                    case "1":
                        MaxWordsFinder.main(new String[0]);
                        break;

                    case "2":
                        CaesarCipher.main(new String[0]);
                        break;

                    case "3":
                        HtmlTagCounter.main(new String[0]);
                        break;

                    case "0":
                        System.out.println("Program finished.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option. Try again.");
                }

            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}