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
        System.out.println("                          CAR RENTAL SYSTEM");
        System.out.println("===========================================================================");
        System.out.println();
        ConsoleUtil.PrintWithSpacing("Mata Kuliah      : Pemrograman Berorientasi Objek ");
        ConsoleUtil.PrintWithSpacing("Kelas            : IF504");
        ConsoleUtil.PrintWithSpacing("Prodi            : PJJ Informatika");
        ConsoleUtil.PrintWithSpacing("Dosen            : Andi Asvin M. Suradi, S.Kom., M.T.");
        ConsoleUtil.PrintWithSpacing("Nama Mahasiswa   : Muhammad Fadhli Majid - 250401010080");
        System.out.println();
        System.out.println("===========================================================================");
        System.out.println();

        if (pageTitle != null && !pageTitle.isBlank()) {
            ConsoleUtil.PrintWithSpacing(pageTitle.toUpperCase());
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
