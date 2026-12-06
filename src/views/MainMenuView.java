package views;

import utils.ConsoleUtil;

public class MainMenuView extends BaseView {

    public void display() {
        displayHeader("Menu Utama");

        ConsoleUtil.PrintlnWithSpacing("Selamat datang!");
        ConsoleUtil.PrintlnWithSpacing("Atur penyewaan mobil Anda dari sini.");
        System.out.println();

        ConsoleUtil.PrintlnWithSpacing("1. Katalog Mobil");
        ConsoleUtil.PrintlnWithSpacing("2. Sewa Mobil");
        ConsoleUtil.PrintlnWithSpacing("3. Kembalikan Mobil");
        ConsoleUtil.PrintlnWithSpacing("4. Riwayat Penyewaan");
        System.out.println();
        ConsoleUtil.PrintlnWithSpacing("0. Keluar");

        displayFooter();
        ConsoleUtil.PrintWithSpacing("Pilih opsi: ");
    }
}
