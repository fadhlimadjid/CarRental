package models;

public class Rental {

    private final Car car;
    private final String customerName;
    private final int rentalDuration;
    private final double totalCost;
    private boolean isActive;

    public Rental(Car car, String customerName, int rentalDuration) {
        if (car == null) {
            throw new IllegalArgumentException("Car cannot be null.");
        }
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be null or empty.");
        }
        if (rentalDuration <= 0) {
            throw new IllegalArgumentException("Rental duration must be greater than zero.");
        }

        this.car = car;
        this.customerName = customerName.trim();
        this.rentalDuration = rentalDuration;
        this.totalCost = car.getRentalRate() * rentalDuration;
        this.isActive = true;
    }

    public Car getCar() {
        return car;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRentalDuration() {
        return rentalDuration;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public boolean isActive() {
        return isActive;
    }

    public void deactivate() {
        this.isActive = false;
    }
}
