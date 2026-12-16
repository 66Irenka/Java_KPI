package tests;

import model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TransportTest {

    @Test
    void testBusPassengers() {
        Bus bus = new Bus(3);

        bus.boardPassenger(new Human("Ivan"));
        bus.boardPassenger(new Firefighter("Andrii"));
        bus.boardPassenger(new Policeman("Oleh"));

        assertEquals(3, bus.getMaxSeats());
        assertEquals(3, bus.getOccupiedSeats());
    }

    @Test
    void testTaxiPassengers() {
        Taxi taxi = new Taxi(3);

        taxi.boardPassenger(new Human("Anna"));
        taxi.boardPassenger(new Firefighter("Petro"));
        taxi.boardPassenger(new Policeman("Dmytro"));

        assertEquals(3, taxi.getOccupiedSeats());
    }

    @Test
    void testFireTruckPassengers() {
        FireTruck fireTruck = new FireTruck(2);

        fireTruck.boardPassenger(new Firefighter("Maksym"));
        fireTruck.boardPassenger(new Firefighter("Roman"));

        assertEquals(2, fireTruck.getOccupiedSeats());
    }

    @Test
    void testPoliceCarPassengers() {
        PoliceCar policeCar = new PoliceCar(2);

        policeCar.boardPassenger(new Policeman("Viktor"));
        policeCar.boardPassenger(new Policeman("Serhii"));

        assertEquals(2, policeCar.getOccupiedSeats());
    }

    @Test
    void testRemovePassenger() {
        Bus bus = new Bus(5);
        Human passenger = new Human("Ivan");

        bus.boardPassenger(passenger);
        bus.removePassenger(passenger);

        assertEquals(0, bus.getOccupiedSeats());
    }

    @Test
    void testVehicleOverflow() {
        Taxi taxi = new Taxi(1);

        taxi.boardPassenger(new Human("Anna"));

        assertThrows(IllegalStateException.class, () -> {
            taxi.boardPassenger(new Human("Maria"));
        });

        assertEquals(1, taxi.getOccupiedSeats());
    }

    @Test
    void testRemoveAbsentPassenger() {
        Bus bus = new Bus(5);

        assertThrows(IllegalArgumentException.class, () -> {
            bus.removePassenger(new Human("Ivan"));
        });
    }

    @Test
    void testRoadPassengerCount() {
        Road road = new Road();

        Bus bus = new Bus(10);
        Taxi taxi = new Taxi(4);
        FireTruck fireTruck = new FireTruck(6);
        PoliceCar policeCar = new PoliceCar(4);

        bus.boardPassenger(new Human("Ivan"));
        bus.boardPassenger(new Human("Olena"));
        taxi.boardPassenger(new Human("Anna"));
        fireTruck.boardPassenger(new Firefighter("Roman"));
        policeCar.boardPassenger(new Policeman("Viktor"));

        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);

        assertEquals(5, road.getCountOfHumans());
    }

    @Test
    void testInvalidCapacity() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Bus(0);
        });
    }
}