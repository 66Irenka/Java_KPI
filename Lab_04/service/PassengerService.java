package service;

import model.Human;
import model.Road;
import model.Vehicle;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerService {

    public void savePassengers(Road road, String fileName)
            throws IOException {

        List<Human> passengers = new ArrayList<>();

        for (Vehicle<? extends Human> vehicle : road.getCarsInRoad()) {
            passengers.addAll(vehicle.getPassengers());
        }

        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(fileName))) {

            output.writeObject(passengers);
        }
    }

    public List<Human> loadPassengers(String fileName)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(fileName))) {

            Object data = input.readObject();

            if (!(data instanceof List<?>)) {
                throw new IOException("Invalid file format");
            }

            List<Human> passengers = new ArrayList<>();

            for (Object item : (List<?>) data) {
                if (!(item instanceof Human)) {
                    throw new IOException("Invalid passenger type");
                }

                passengers.add((Human) item);
            }

            return passengers;
        }
    }
}