package models;

public class SUV extends Car {

    private static final String CATEGORY = "SUV";
    private static final double DEFAULT_DAILY_RENTAL_COST = 300000;

    public SUV(String brand, String model, double dailyRentalCost, String licensePlate) {
        super(brand, model, dailyRentalCost, licensePlate);
    }

    // constructor for creating a SUV with default daily rental cost
    public SUV(String brand, String model, String licensePlate) {
        super(brand, model, DEFAULT_DAILY_RENTAL_COST, licensePlate);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Category: " + CATEGORY);
    }
}
