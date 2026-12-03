package models;

public class MPV extends Car {

    private static final String CATEGORY = "MPV";
    private static final double DEFAULT_DAILY_RENTAL_COST = 200000;

    public MPV(String brand, String model, double dailyRentalCost, String licensePlate) {
        super(brand, model, dailyRentalCost, licensePlate);
    }

    // constructor for creating a MPV with default daily rental cost
    public MPV(String brand, String model, String licensePlate) {
        super(brand, model, DEFAULT_DAILY_RENTAL_COST, licensePlate);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Category: " + CATEGORY);
    }
}
