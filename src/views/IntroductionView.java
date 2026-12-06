package views;

import utils.ConsoleUtil;

public class IntroductionView extends BaseView {

    public void display() {
        displayHeader(null);

        ConsoleUtil.PrintlnWithSpacing("Selamat datang di Sistem Manajemen Penyewaan Mobil!");
        System.out.println();
        ConsoleUtil.PrintlnWithSpacing("Aplikasi ini dirancang untuk memudahkan proses penyewaan mobil, mulai");
        ConsoleUtil.PrintlnWithSpacing("dari memilih kendaraan hingga menyelesaikan proses pengembaliannya.");
        System.out.println();
        ConsoleUtil.PrintlnWithSpacing("Melalui aplikasi ini, Anda dapat melihat berbagai pilihan mobil beserta");
        ConsoleUtil.PrintlnWithSpacing("tarif sewanya, melakukan transaksi penyewaan, mengembalikan mobil, serta");
        ConsoleUtil.PrintlnWithSpacing("memantau riwayat penyewaan yang telah dilakukan.");
        System.out.println();
        ConsoleUtil.PrintlnWithSpacing("Kami berharap aplikasi ini dapat memberikan pengalaman penyewaan yang");
        ConsoleUtil.PrintlnWithSpacing("mudah, praktis, dan terorganisir.");
        System.out.println();
        ConsoleUtil.PrintlnWithSpacing("Selamat menggunakan aplikasi!");

        displayFooter();
    }
}
