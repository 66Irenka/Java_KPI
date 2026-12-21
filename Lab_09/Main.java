
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            while (true) {

                System.out.println(
                        "\n===== LABORATORY WORK 9 =====");

                System.out.println("1. Bank transfer test");
                System.out.println("2. Producer-Consumer");
                System.out.println("0. Exit");

                System.out.print("Select an option: ");

                String choice = scanner.nextLine().trim();

                try {

                    switch (choice) {

                        case "1":
                            BankTest.main(new String[0]);
                            break;

                        case "2":
                            ProducerConsumerDemo.main(
                                    new String[0]);
                            break;

                        case "0":
                            System.out.println(
                                    "Program finished.");
                            return;

                        default:
                            System.out.println(
                                    "Invalid option. Try again.");
                    }

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    System.out.println(
                            "Program interrupted.");

                    return;
                }
            }
        }
    }
}
