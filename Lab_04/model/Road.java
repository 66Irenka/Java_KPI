package model;

import java.util.ArrayList;
import java.util.List;

public class Road {

    private final List<Vehicle<? extends Human>> carsInRoad =
            new ArrayList<>();

    public void addCarToRoad(Vehicle<? extends Human> vehicle) {
        carsInRoad.add(vehicle);
    }

    public int getCountOfHumans() {
        int count = 0;  

        for (Vehicle<? extends Human> vehicle : carsInRoad) {
            count += vehicle.getOccupiedSeats();
        }

        return count;
    }

    public List<Vehicle<? extends Human>> getCarsInRoad() {
        return new ArrayList<>(carsInRoad);
    }
}