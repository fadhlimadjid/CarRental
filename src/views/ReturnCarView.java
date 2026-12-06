package views;

import models.Rental;
import services.RentalService;
import utils.ConsoleUtil;
import utils.CurrencyUtil;

public class ReturnCarView extends BaseView {

    private final RentalService rentalService;
    private final ConsoleUtil console;

    public ReturnCarView(
            RentalService rentalService,
            ConsoleUtil console
    ) {
        this.rentalService = rentalService;
        this.console = console;
    }

    private Rental collectActiveRental() {
        String licensePlate = "";

        while (licensePlate.isBlank()) {
            ConsoleUtil.PrintWithSpacing("Nomor Polisi: ");
            licensePlate = console.readLine();

            if (licensePlate.isBlank()) {
                ConsoleUtil.PrintlnWithSpacing("Nomor polisi tidak boleh kosong.");
            }
        }

        Rental rental = rentalService.findActiveRentalByLicensePlate(licensePlate);
        if (rental == null) {
            while (true) {
                ConsoleUtil.PrintlnWithSpacing("Tidak ditemukan penyewaan aktif dengan nomor polisi tersebut.");
                ConsoleUtil.PrintWithSpacing("Apakah Anda ingin menginput ulang nomor polisi? (Y/n): ");
                String confirmation = console.readLine();
                if (confirmation.isBlank() || confirmation.equalsIgnoreCase("y")) {
                    displayHeader("Kembalikan Mobil");
                    return collectActiveRental();
                }
                if (confirmation.equalsIgnoreCase("n")) {
                    return null;
                }
                ConsoleUtil.PrintlnWithSpacing("Pilihan tidak valid. Masukkan Y atau N.");
            }
        }

        return rental;
    }

    private boolean displayReturnConfirmation(Rental rental) {
        displayHeader("Kembalikan Mobil");

        ConsoleUtil.PrintlnWithSpacing("Ringkasan Penyewaan");
        System.out.println("-------------------------------------------");

        ConsoleUtil.PrintlnWithSpacing("Nama Penyewa  : " + rental.getCustomerName());
        ConsoleUtil.PrintlnWithSpacing("Mobil         : " + rental.getCar().getBrand() + " " + rental.getCar().getModel());
        ConsoleUtil.PrintlnWithSpacing("Nomor Polisi  : " + rental.getCar().getLicensePlate());
        ConsoleUtil.PrintlnWithSpacing("Durasi Sewa   : " + rental.getRentalDuration() + " hari");
        ConsoleUtil.PrintlnWithSpacing("Total Biaya   : " + CurrencyUtil.formatRupiah(rental.getTotalCost()));

        System.out.println("-------------------------------------------");
        System.out.println();

        while (true) {
            ConsoleUtil.PrintWithSpacing("Apakah Anda ingin mengembalikan mobil? (Y/n): ");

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
        displayHeader("Kembalikan Mobil");

        Rental rental = collectActiveRental();
        if (rental != null) {
            if (displayReturnConfirmation(rental)) {
                rentalService.returnCar(rental);
                ConsoleUtil.PrintlnWithSpacing("Pengembalian berhasil!");
            } else {
                ConsoleUtil.PrintlnWithSpacing("Pengembalian dibatalkan.");
            }
        }

        displayFooter();
        console.pause("Tekan Enter untuk kembali ke menu utama...");
    }
}
