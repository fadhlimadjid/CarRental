package views;

import utils.ConsoleUtil;

public class IntroductionView extends BaseView {

    public void display() {
        displayHeader(null);

        ConsoleUtil.PrintWithSpacing("Selamat datang di Sistem Manajemen Penyewaan Mobil!");
        System.out.println();
        ConsoleUtil.PrintWithSpacing("Aplikasi ini dirancang untuk memudahkan proses penyewaan mobil, mulai");
        ConsoleUtil.PrintWithSpacing("dari memilih kendaraan hingga menyelesaikan proses pengembaliannya.");
        System.out.println();
        ConsoleUtil.PrintWithSpacing("Melalui aplikasi ini, Anda dapat melihat berbagai pilihan mobil beserta");
        ConsoleUtil.PrintWithSpacing("tarif sewanya, melakukan transaksi penyewaan, mengembalikan mobil, serta");
        ConsoleUtil.PrintWithSpacing("memantau riwayat penyewaan yang telah dilakukan.");
        System.out.println();
        ConsoleUtil.PrintWithSpacing("Kami berharap aplikasi ini dapat memberikan pengalaman penyewaan yang");
        ConsoleUtil.PrintWithSpacing("mudah, praktis, dan terorganisir.");
        System.out.println();
        ConsoleUtil.PrintWithSpacing("Selamat menggunakan aplikasi!");

        displayFooter();
    }
}
