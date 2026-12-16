package controller;

import model.*;
import service.PassengerService;
import view.TransportView;

import java.io.IOException;

public class TransportController {

    private final Road road = new Road();
    private final TransportView view = new TransportView();
    private final PassengerService service = new PassengerService();

    private static final String FILE_NAME = "passengers.dat";

    private void initializeVehicles() {

        Bus bus = new Bus(20);
        bus.boardPassenger(new Human("Ivan"));
        bus.boardPassenger(new Human("Olena"));
        bus.boardPassenger(new Firefighter("Andrii"));
        bus.boardPassenger(new Policeman("Oleh"));
        bus.boardPassenger(new Human("Maria"));

        Taxi taxi = new Taxi(4);
        taxi.boardPassenger(new Human("Anna"));
        taxi.boardPassenger(new Firefighter("Petro"));
        taxi.boardPassenger(new Policeman("Dmytro"));

        FireTruck fireTruck = new FireTruck(6);
        fireTruck.boardPassenger(new Firefighter("Maksym"));
        fireTruck.boardPassenger(new Firefighter("Roman"));

        PoliceCar policeCar = new PoliceCar(4);
        policeCar.boardPassenger(new Policeman("Viktor"));
        policeCar.boardPassenger(new Policeman("Serhii"));

        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);
    }

    public void run() {

        initializeVehicles();

        boolean running = true;

        while (running) {

            view.showMenu();
            String command = view.readCommand();

            try {
                switch (command) {

                    case "1":
                        view.showVehicles(road);
                        break;

                    case "2":
                        view.showTotalPassengers(
                                road.getCountOfHumans());
                        break;

                    case "3":
                        service.savePassengers(road, FILE_NAME);
                        view.showMessage(
                                "Passengers saved successfully.");
                        break;

                    case "4":
                        view.showPassengers(
                                service.loadPassengers(FILE_NAME));
                        break;

                    case "0":
                        running = false;
                        view.showMessage("Program finished.");
                        break;

                    default:
                        view.showError("Invalid menu option.");
                }

            } catch (IOException | ClassNotFoundException e) {
                view.showError(e.getMessage());
            }
        }
    }
}