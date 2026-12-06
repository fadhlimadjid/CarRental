package services;

import java.util.ArrayList;
import java.util.List;
import models.Car;
import models.MPV;
import models.SUV;
import models.Sedan;

public class CarService {

    private final List<Car> cars;

    public CarService() {
        this.cars = new ArrayList<>();
    }

    public void initializeCars() {
        addCar(new Sedan("Toyota", "Camry", "D 1234 ABC"));
        addCar(new SUV("Honda", "CR-V", "D 5678 XYZ"));
        addCar(new MPV("Mitsubishi", "Xpander", "D 9012 DEF"));
        addCar(new Sedan("Honda", "Civic", "D 3456 GHI"));
    }

    public boolean isLicensePlateRegistered(String licensePlate) {
        for (Car car : cars) {
            if (car.getLicensePlate().equals(licensePlate.trim().toUpperCase())) {
                return true;
            }
        }
        return false;
    }

    public void addCar(Car car) {
        if (car == null) {
            throw new IllegalArgumentException("Car cannot be null.");
        }
        if (isLicensePlateRegistered(car.getLicensePlate())) {
            throw new IllegalArgumentException("License plate already registered: " + car.getLicensePlate());
        }
        cars.add(car);
    }

    public List<Car> getAllCars() {
        return new ArrayList<>(cars);
    }

    public List<Car> getAllCars(boolean onlyAvailable) {
        List<Car> result = new ArrayList<>();
        for (Car car : cars) {
            if (!onlyAvailable || car.getAvailability()) {
                result.add(car);
            }
        }
        return result;
    }

    public Car findCarByLicensePlate(String licensePlate) {
        for (Car car : cars) {
            if (car.getLicensePlate().equals(licensePlate.trim().toUpperCase())) {
                return car;
            }
        }
        return null;
    }
}
