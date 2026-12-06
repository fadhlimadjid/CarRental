package views;

import java.util.List;
import models.Rental;
import services.RentalService;
import utils.ConsoleUtil;
import utils.CurrencyUtil;

public class RentalHistoryView extends BaseView {

    private final RentalService rentalService;
    private final ConsoleUtil console;

    public RentalHistoryView(
            RentalService rentalService,
            ConsoleUtil console
    ) {
        this.rentalService = rentalService;
        this.console = console;
    }

    public void display() {
        displayHeader("Riwayat Penyewaan");

        List<Rental> rentals = rentalService.getAllRentals();

        if (rentals.isEmpty()) {
            ConsoleUtil.PrintlnWithSpacing("Belum ada riwayat penyewaan.");
        } else {
            for (int i = 0; i < rentals.size(); i++) {
                Rental rental = rentals.get(i);

                ConsoleUtil.PrintlnWithSpacing("[" + (i + 1) + "] " + rental.getCar().getBrand() + " " + rental.getCar().getModel());
                System.out.println("-------------------------------------------");

                ConsoleUtil.PrintlnWithSpacing("Nama Penyewa  : " + rental.getCustomerName());
                ConsoleUtil.PrintlnWithSpacing("Nomor Polisi  : " + rental.getCar().getLicensePlate());
                ConsoleUtil.PrintlnWithSpacing("Durasi Sewa   : " + rental.getRentalDuration() + " hari");
                ConsoleUtil.PrintlnWithSpacing("Total Biaya   : " + CurrencyUtil.formatRupiah(rental.getTotalCost()));
                ConsoleUtil.PrintlnWithSpacing("Status        : " + (rental.isActive() ? "Aktif" : "Selesai"));
                System.out.println();
            }
        }

        displayFooter();
        console.pause("Tekan Enter untuk kembali ke menu utama...");
    }
}

