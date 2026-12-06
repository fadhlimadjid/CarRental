package models;

public record RentalRequest(
    String customerName,
    Car selectedCar,
    int rentalDuration
) {}