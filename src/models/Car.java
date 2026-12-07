package models;

import utils.ConsoleUtil;
import utils.CurrencyUtil;

public class Car {

    private final String brand;
    private final String model;
    private final String licensePlate;
    private double rentalRate;
    private boolean available;

    public Car(String brand, String model, double rentalRate, String licensePlate) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be null or empty.");
        }
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Model cannot be null or empty.");
        }
        if (licensePlate == null || licensePlate.trim().isEmpty()) {
            throw new IllegalArgumentException("License plate cannot be null or empty.");
        }

        this.brand = brand;
        this.model = model;
        this.rentalRate = validateRentalRate(rentalRate);
        this.licensePlate = licensePlate.trim().toUpperCase();
        this.available = true;
    }

    private double validateRentalRate(double rentalRate) {
        if (rentalRate < 0) {
            throw new IllegalArgumentException("Rental cost cannot be negative.");
        }

        return rentalRate;
    }

    public String getCategory() {
        return "Unknown";
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public double getRentalRate() {
        return rentalRate;
    }

    public boolean getAvailability() {
        return available;
    }

    public void setRentalRate(double rentalRate) {
        this.rentalRate = validateRentalRate(rentalRate);
    }

    public void setAvailability(boolean available) {
        this.available = available;
    }

    public void displayInfo() {
        ConsoleUtil.PrintlnWithSpacing(brand + " " + model);
        ConsoleUtil.PrintlnWithSpacing("-------------------------------------------");
        ConsoleUtil.PrintlnWithSpacing("Kategori: " + getCategory());
        ConsoleUtil.PrintlnWithSpacing("Nomor Polisi: " + licensePlate);
        ConsoleUtil.PrintlnWithSpacing("Tarif Sewa (per hari): " + CurrencyUtil.formatRupiah(rentalRate));
        ConsoleUtil.PrintlnWithSpacing("Tersedia: " + (available ? "Ya" : "Tidak"));
    }

    public void displayInfo(int index) {
        ConsoleUtil.PrintlnWithSpacing(index + ". " + brand + " " + model);
        ConsoleUtil.PrintlnWithSpacing("-------------------------------------------");
        ConsoleUtil.PrintlnWithSpacing("Kategori: " + getCategory());
        ConsoleUtil.PrintlnWithSpacing("Nomor Polisi: " + licensePlate);
        ConsoleUtil.PrintlnWithSpacing("Tarif Sewa (per hari): " + CurrencyUtil.formatRupiah(rentalRate));
        ConsoleUtil.PrintlnWithSpacing("Tersedia: " + (available ? "Ya" : "Tidak"));
    }
}
