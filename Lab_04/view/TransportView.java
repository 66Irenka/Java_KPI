package view;

import model.Human;
import model.Road;
import model.Vehicle;

import java.util.List;
import java.util.Scanner;

public class TransportView {

    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n===== TRANSPORT SYSTEM =====");
        System.out.println("1. Show all vehicles");
        System.out.println("2. Show total number of passengers");
        System.out.println("3. Save passengers to file");
        System.out.println("4. Load passengers from file");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    public String readCommand() {
        return scanner.nextLine().trim();
    }

    public void showVehicles(Road road) {
        System.out.println("\n===== VEHICLES =====");

        for (Vehicle<? extends Human> vehicle : road.getCarsInRoad()) {
            System.out.println("\n" + vehicle);

            for (Human passenger : vehicle.getPassengers()) {
                System.out.println("  - " + passenger);
            }
        }
    }

    public void showTotalPassengers(int count) {
        System.out.println("Total passengers on the road: " + count);
    }

    public void showPassengers(List<Human> passengers) {
        System.out.println("\n===== LOADED PASSENGERS =====");

        for (Human passenger : passengers) {
            System.out.println(passenger);
        }

        System.out.println("Total: " + passengers.size());
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showError(String message) {
        System.out.println("Error: " + message);
    }
}