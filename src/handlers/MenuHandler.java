package handlers;

import utils.ConsoleUtil;
import views.IntroductionView;
import views.MainMenuView;

public class MenuHandler {

    private final ConsoleUtil console;
    private final MainMenuView mainMenuView;
    private final IntroductionView introductionView;

    public MenuHandler(ConsoleUtil console) {
        if (console == null) {
            throw new IllegalArgumentException("Console utility cannot be null.");
        }

        this.console = console;
        this.mainMenuView = new MainMenuView();
        this.introductionView = new IntroductionView();
    }

    public void run() {
        boolean running = true;

        while (running) {
            introductionView.display();
            console.pause("Tekan Enter untuk melanjutkan...");

            mainMenuView.display();

            String choice = console.readLine();

            switch (choice) {
                case "1" ->
                    showNotImplemented("Katalog Mobil");
                case "2" ->
                    showNotImplemented("Sewa Mobil");
                case "3" ->
                    showNotImplemented("Kembalikan Mobil");
                case "4" ->
                    showNotImplemented("Riwayat Sewa");
                case "0" ->
                    running = false;
                default -> {
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                    console.pause("Tekan Enter untuk melanjutkan...");
                }
            }
        }

        System.out.println();
        System.out.println("Terima kasih telah menggunakan Sistem Sewa Mobil!");
    }

    private void showNotImplemented(String featureName) {
        System.out.println();
        System.out.println(featureName + " belum diimplementasikan.");
        console.pause("Tekan Enter untuk kembali ke menu utama...");
    }
}
