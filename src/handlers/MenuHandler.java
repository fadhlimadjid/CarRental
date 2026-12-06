package handlers;

import services.CarService;
import services.RentalService;
import utils.ConsoleUtil;
import views.CarView;
import views.IntroductionView;
import views.MainMenuView;
import views.RentCarView;
import views.RentalHistoryView;
import views.ReturnCarView;

public class MenuHandler {

    private final ConsoleUtil console;
    private final IntroductionView introductionView;
    private final MainMenuView mainMenuView;
    private final CarView carView;
    private final RentCarView rentCarView;
    private final ReturnCarView returnCarView;
    private final RentalHistoryView rentalHistoryView;

    private final CarService carService;
    private final RentalService rentalService;

    public MenuHandler(ConsoleUtil console) {
        if (console == null) {
            throw new IllegalArgumentException("Console utility cannot be null.");
        }

        this.console = console;
        this.introductionView = new IntroductionView();
        this.mainMenuView = new MainMenuView();

        this.carService = new CarService();
        this.carService.initializeCars();

        this.rentalService = new RentalService(this.carService);

        this.carView = new CarView(this.carService, this.console);
        this.rentCarView = new RentCarView(this.carService, this.rentalService, this.console);
        this.returnCarView = new ReturnCarView(this.rentalService, this.console);
        this.rentalHistoryView = new RentalHistoryView(this.rentalService, this.console); 
    }

    public void run() {
        boolean running = true;

        introductionView.display();
        console.pause("Tekan Enter untuk melanjutkan...");

        while (running) {
            mainMenuView.display();

            String choice = console.readLine();

            switch (choice) {
                case "1" ->
                    carView.display();
                case "2" ->
                    rentCarView.display();
                case "3" ->
                    returnCarView.display();
                case "4" ->
                    rentalHistoryView.display();
                case "0" ->
                    running = false;
                default -> {
                    System.out.println();
                    ConsoleUtil.PrintlnWithSpacing("Pilihan tidak valid. Silakan coba lagi.");
                    console.pause("Tekan Enter untuk melanjutkan...");
                }
            }
        }

        System.out.println();
        System.out.println("Terima kasih telah menggunakan Sistem Sewa Mobil!");
    }
}
