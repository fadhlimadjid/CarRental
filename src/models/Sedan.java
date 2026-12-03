package models;

public class Sedan extends Car {

    private static final String CATEGORY = "Sedan";
    private static final double DEFAULT_DAILY_RENTAL_COST = 100000;

    public Sedan(String brand, String model, double dailyRentalCost, String licensePlate) {
        super(brand, model, dailyRentalCost, licensePlate);
    }

    // constructor for creating a Sedan with default daily rental cost
    public Sedan(String brand, String model, String licensePlate) {
        super(brand, model, DEFAULT_DAILY_RENTAL_COST, licensePlate);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Category: " + CATEGORY);
    }
}
