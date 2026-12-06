package views;

import java.util.List;
import models.Car;
import models.RentalRequest;
import services.CarService;
import services.RentalService;
import utils.ConsoleUtil;
import utils.CurrencyUtil;

public class RentCarView extends BaseView {

    private final CarService carService;
    private final RentalService rentalService;
    private final ConsoleUtil console;

    public RentCarView(
            CarService carService,
            RentalService rentalService,
            ConsoleUtil console
    ) {
        this.carService = carService;
        this.rentalService = rentalService;
        this.console = console;
    }

    private RentalRequest collectRentalDetails() {
        List<Car> availableCars = carService.getAllCars(true);

        if (availableCars.isEmpty()) {
            ConsoleUtil.PrintlnWithSpacing("Maaf, saat ini tidak ada mobil yang tersedia.");
            return null;
        }

        ConsoleUtil.PrintlnWithSpacing("Berikut adalah daftar mobil yang tersedia untuk disewa:");
        System.out.println();

        for (Car car : availableCars) {
            car.displayInfo(availableCars.indexOf(car) + 1);
            System.out.println();
        }

        System.out.println();
        ConsoleUtil.PrintlnWithSpacing("Silakan masukkan detail penyewaan:");
        System.out.println();

        String customerName = "";
        while (customerName.isBlank()) {
            ConsoleUtil.PrintWithSpacing("Nama Penyewa               : ");
            customerName = console.readLine();

            if (customerName.isBlank()) {
                ConsoleUtil.PrintlnWithSpacing("Nama penyewa tidak boleh kosong.");
            }
        }

        Car selectedCar = null;
        while (selectedCar == null) {
            ConsoleUtil.PrintWithSpacing("Pilihan Mobil (nomor urut) : ");
            String selectedIndex = console.readLine();

            try {
                int carIndex = Integer.parseInt(selectedIndex) - 1;

                if (carIndex < 0 || carIndex >= availableCars.size()) {
                    ConsoleUtil.PrintlnWithSpacing("Pilihan mobil tidak valid. Silakan coba lagi.");
                    continue;
                }

                selectedCar = availableCars.get(carIndex);

            } catch (NumberFormatException e) {
                ConsoleUtil.PrintlnWithSpacing("Masukkan nomor pilihan yang valid.");
            }
        }

        int rentalDuration = 0;
        while (rentalDuration <= 0) {
            ConsoleUtil.PrintWithSpacing("Durasi Sewa (hari)         : ");
            String durationInput = console.readLine();

            try {
                rentalDuration = Integer.parseInt(durationInput);

                if (rentalDuration <= 0) {
                    ConsoleUtil.PrintlnWithSpacing("Durasi sewa harus lebih dari 0 hari.");
                }

            } catch (NumberFormatException e) {
                ConsoleUtil.PrintlnWithSpacing("Durasi sewa harus berupa angka.");
            }
        }

        return new RentalRequest(customerName, selectedCar, rentalDuration);
    }

    private boolean displayRentalConfirmation(RentalRequest request) {
        displayHeader("Sewa Mobil");

        double totalCost = request.selectedCar().getRentalRate()
                * request.rentalDuration();

        ConsoleUtil.PrintlnWithSpacing("Ringkasan Penyewaan");
        System.out.println("-------------------------------------------");

        ConsoleUtil.PrintlnWithSpacing("Nama Penyewa  : " + request.customerName());
        ConsoleUtil.PrintlnWithSpacing("Mobil         : " + request.selectedCar().getBrand() + " " + request.selectedCar().getModel());
        ConsoleUtil.PrintlnWithSpacing("Nomor Polisi  : " + request.selectedCar().getLicensePlate());
        ConsoleUtil.PrintlnWithSpacing("Durasi Sewa   : " + request.rentalDuration() + " hari");
        ConsoleUtil.PrintlnWithSpacing("Total Biaya   : " + CurrencyUtil.formatRupiah(totalCost));

        System.out.println("-------------------------------------------");
        System.out.println();

        while (true) {
            ConsoleUtil.PrintWithSpacing("Apakah Anda ingin melanjutkan penyewaan? (Y/n): ");

            String confirmation = console.readLine();

            if (confirmation.isBlank() || confirmation.equalsIgnoreCase("y")) {
                return true;
            }

            if (confirmation.equalsIgnoreCase("n")) {
                return false;
            }

            ConsoleUtil.PrintlnWithSpacing("Pilihan tidak valid. Masukkan Y atau N.");
        }
    }

    public void display() {
        displayHeader("Sewa Mobil");

        RentalRequest rentalRequest = collectRentalDetails();
        if (rentalRequest != null) {
            if (displayRentalConfirmation(rentalRequest)) {
                rentalService.rentCar(
                        rentalRequest.customerName(),
                        rentalRequest.selectedCar().getLicensePlate(),
                        rentalRequest.rentalDuration()
                );

                ConsoleUtil.PrintlnWithSpacing("Penyewaan berhasil!");
            } else {
                ConsoleUtil.PrintlnWithSpacing("Penyewaan dibatalkan.");
            }
        }

        displayFooter();
        console.pause("Tekan Enter untuk kembali ke menu utama...");
    }
}
