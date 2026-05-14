package lab7;

import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        List<Flight> flights = new ArrayList<>();
        flights.add(new Flight(1, "Kyiv", 750));
        flights.add(new Flight(2, "Warsaw", 450));
        flights.add(new Flight(3, "London", 2400));
        flights.add(new Flight(4, "Odessa", 480));
        flights.add(new Flight(5, "Paris", 2100));
        flights.add(new Flight(6, "Berlin", 1300));

        System.out.println("INITIAL LIST");
        flights.forEach(System.out::println);

        System.out.println("\nFILTER (distance >= 500)");
        List<Flight> longFlights = flights.stream()
                .filter(f -> f.getDistance() >= 500)
                .collect(Collectors.toList());
        longFlights.forEach(System.out::println);

        System.out.println("\nMAP (cities)");
        List<String> cities = flights.stream()
                .map(Flight::getCity)
                .collect(Collectors.toList());
        cities.forEach(System.out::println);

        System.out.println("\nSORTED BY DISTANCE");
        flights.stream()
                .sorted(Comparator.comparingInt(Flight::getDistance))
                .forEach(System.out::println);

        System.out.println("\nREDUCE (total distance)");
        int totalDistance = flights.stream()
                .mapToInt(Flight::getDistance)
                .sum();
        System.out.println("Total distance = " + totalDistance + " km");

        System.out.println("\nANYMATCH (distance > 2000)");
        boolean hasLong = flights.stream()
                .anyMatch(f -> f.getDistance() > 2000);
        System.out.println("Has flight > 2000 km? " + hasLong);

        int sumImperative = 0;
        for (Flight f : flights) {
            sumImperative += f.getDistance();
        }
        System.out.println("\nImperative sum = " + sumImperative + " km");
        System.out.println("Stream sum = " + totalDistance + " km");
    }
}
