package services;

import java.util.ArrayList;
import java.util.List;
import models.Car;
import models.Rental;

public class RentalService {

    private final CarService carService;
    private final List<Rental> rentals;

    public RentalService(CarService carService) {
        if (carService == null) {
            throw new IllegalArgumentException("Car service cannot be null.");
        }

        this.carService = carService;
        this.rentals = new ArrayList<>();
    }

    public Rental rentCar(String customerName, String licensePlate, int rentalDuration) {
        Car car = carService.findCarByLicensePlate(licensePlate);

        if (car == null) {
            throw new IllegalArgumentException("Car not found: " + licensePlate);
        }

        if (!car.getAvailability()) {
            throw new IllegalStateException("Car is currently unavailable: " + licensePlate);
        }

        Rental rental = new Rental(car, customerName, rentalDuration);

        rentals.add(rental);
        car.setAvailability(false);

        return rental;
    }

    public Rental findActiveRentalByLicensePlate(String licensePlate) {
        if (licensePlate == null || licensePlate.trim().isEmpty()) {
            throw new IllegalArgumentException("License plate cannot be null or empty.");
        }

        String normalizedPlate = licensePlate.trim().toUpperCase();

        for (Rental rental : rentals) {
            if (rental.isActive()
                    && rental.getCar().getLicensePlate().equals(normalizedPlate)) {
                return rental;
            }
        }

        return null;
    }

    public void returnCar(Rental rental) {
        if (rental == null) {
            throw new IllegalArgumentException("Rental not found.");
        }
        if (!rental.isActive()) {
            throw new IllegalArgumentException("No active rental found for license plate: " + rental.getCar().getLicensePlate());
        }

        rental.deactivate();
        rental.getCar().setAvailability(true);
    }

    public List<Rental> getAllRentals() {
        return new ArrayList<>(rentals);
    }

    public List<Rental> getActiveRentals() {
        List<Rental> result = new ArrayList<>();

        for (Rental rental : rentals) {
            if (rental.isActive()) {
                result.add(rental);
            }
        }

        return result;
    }
}
