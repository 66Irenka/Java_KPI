package model;

import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle<T extends Human> {

    private final int maxSeats;
    private final List<T> passengers = new ArrayList<>();

    public Vehicle(int maxSeats) {
        if (maxSeats <= 0) {
            throw new IllegalArgumentException(
                    "Number of seats must be positive");
        }

        this.maxSeats = maxSeats;
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    public void boardPassenger(T passenger) {
        if (passengers.size() >= maxSeats) {
            throw new IllegalStateException(
                    "No available seats");
        }

        passengers.add(passenger);
    }

    public void removePassenger(T passenger) {
        if (!passengers.remove(passenger)) {
            throw new IllegalArgumentException(
                    "Passenger is not in the vehicle");
        }
    }

    public List<T> getPassengers() {
        return new ArrayList<>(passengers);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + ": " + getOccupiedSeats()
                + "/" + maxSeats + " seats occupied";
    }
}