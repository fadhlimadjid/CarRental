package views;

import utils.ConsoleUtil;

public class BaseView {

    protected void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    protected void displayHeader(String pageTitle) {
        clearScreen();

        System.out.println("===========================================================================");
        System.out.println("                   SISTEM MANAJEMEN PENYEWAAN MOBIL");
        System.out.println("===========================================================================");
        System.out.println();
        ConsoleUtil.PrintlnWithSpacing("Mata Kuliah      : Pemrograman Berorientasi Objek ");
        ConsoleUtil.PrintlnWithSpacing("Kelas            : IF504");
        ConsoleUtil.PrintlnWithSpacing("Prodi            : PJJ Informatika");
        ConsoleUtil.PrintlnWithSpacing("Dosen            : Andi Asvin M. Suradi, S.Kom., M.T.");
        ConsoleUtil.PrintlnWithSpacing("Nama Mahasiswa   : Muhammad Fadhli Majid - 250401010080");
        System.out.println();
        System.out.println("===========================================================================");
        System.out.println();

        if (pageTitle != null && !pageTitle.isBlank()) {
            ConsoleUtil.PrintlnWithSpacing(pageTitle.toUpperCase());
            System.out.println();
            System.out.println("===========================================================================");
            System.out.println();
        }
    }

    protected void displayFooter() {
        System.out.println();
        System.out.println("===========================================================================");
        System.out.println();
    }
}
