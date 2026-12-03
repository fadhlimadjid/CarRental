package views;

import utils.ConsoleUtil;

public class MainMenuView extends BaseView {

    public void display() {
        displayHeader("Main Menu");

        ConsoleUtil.PrintWithSpacing("Selamat datang!");
        ConsoleUtil.PrintWithSpacing("Atur penyewaan mobil Anda dari sini.");
        System.out.println();

        ConsoleUtil.PrintWithSpacing("1. Katalog Mobil");
        ConsoleUtil.PrintWithSpacing("2. Sewa Mobil");
        ConsoleUtil.PrintWithSpacing("3. Kembalikan Mobil");
        ConsoleUtil.PrintWithSpacing("4. Riwayat Penyewaan");
        System.out.println();
        ConsoleUtil.PrintWithSpacing("0. Keluar");

        displayFooter();
        System.out.print("Pilih opsi: ");
    }
}
