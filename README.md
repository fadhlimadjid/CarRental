# Sistem Manajemen Penyewaan Mobil

Aplikasi berbasis Java dengan antarmuka Command Line Interface (CLI)
untuk mengelola proses penyewaan mobil. Project ini dikembangkan sebagai
tugas mata kuliah **Pemrograman Berorientasi Objek (PBO)**.

## Fitur

-   **Katalog Mobil** --- menampilkan daftar mobil, kategori, nomor
    polisi, tarif sewa harian, dan ketersediaan.
-   **Penyewaan Mobil** --- memilih mobil yang tersedia, memasukkan nama
    penyewa dan durasi sewa, melihat ringkasan biaya, lalu mengonfirmasi
    penyewaan.
-   **Pengembalian Mobil** --- mencari penyewaan aktif berdasarkan nomor
    polisi dan mengonfirmasi pengembalian.
-   **Riwayat Penyewaan** --- menampilkan seluruh transaksi, termasuk
    penyewaan yang masih aktif maupun yang sudah selesai.

## Teknologi

-   Java
-   Object-Oriented Programming (OOP)
-   Java Collections Framework (`ArrayList`, `List`)
-   GNU Make untuk proses build dan menjalankan aplikasi

## Persyaratan

-   JDK 19 atau lebih baru
-   GNU Make

JDK 19 diperlukan karena aplikasi menggunakan `Locale.of()` untuk
pemformatan mata uang Rupiah.

Pastikan Java dan Make tersedia melalui terminal:

``` bash
java --version
javac --version
make --version
```

## Menjalankan Aplikasi

Jalankan perintah berikut dari direktori utama project:

``` bash
make run
```

Perintah tersebut akan mengompilasi seluruh file Java ke direktori
`dist/`, kemudian menjalankan aplikasi.

### Perintah Makefile

  -----------------------------------------------------------------------
  Perintah                            Keterangan
  ----------------------------------- -----------------------------------
  `make build`                        Mengompilasi seluruh source code ke
                                      direktori `dist/`.

  `make run`                          Mengompilasi aplikasi, kemudian
                                      menjalankannya.

  `make clean`                        Menghapus direktori hasil kompilasi
                                      (`dist/`).

  -----------------------------------------------------------------------

## Alur Menu

Setelah aplikasi dijalankan, pengguna dapat memilih menu berikut:

  -----------------------------------------------------------------------
  Pilihan                 Menu                    Keterangan
  ----------------------- ----------------------- -----------------------
  `1`                     Katalog Mobil           Melihat seluruh mobil
                                                  yang tersedia dalam
                                                  katalog.

  `2`                     Sewa Mobil              Melakukan transaksi
                                                  penyewaan mobil.

  `3`                     Kembalikan Mobil        Memproses pengembalian
                                                  mobil yang sedang
                                                  disewa.

  `4`                     Riwayat Penyewaan       Melihat seluruh
                                                  transaksi penyewaan.

  `0`                     Keluar                  Menutup aplikasi.

  -----------------------------------------------------------------------

## Data Awal dan Penyimpanan

Aplikasi menyediakan empat data mobil awal yang diinisialisasi saat
aplikasi dijalankan.

Data mobil dan transaksi penyewaan disimpan sementara di dalam memori
menggunakan koleksi Java. Aplikasi belum menggunakan database atau
penyimpanan permanen. Oleh karena itu, seluruh perubahan data akan
hilang ketika aplikasi ditutup.

## Struktur Project

``` text
.
├── src/
│   ├── handlers/
│   │   └── MenuHandler.java
│   ├── models/
│   │   ├── Car.java
│   │   ├── Sedan.java
│   │   ├── SUV.java
│   │   ├── MPV.java
│   │   ├── Rental.java
│   │   └── RentalRequest.java
│   ├── services/
│   │   ├── CarService.java
│   │   └── RentalService.java
│   ├── utils/
│   │   ├── ConsoleUtil.java
│   │   └── CurrencyUtil.java
│   ├── views/
│   │   ├── BaseView.java
│   │   ├── IntroductionView.java
│   │   ├── MainMenuView.java
│   │   ├── CarView.java
│   │   ├── RentCarView.java
│   │   ├── ReturnCarView.java
│   │   └── RentalHistoryView.java
│   └── Main.java
├── .gitignore
├── Makefile
└── README.md
```

### Gambaran Tanggung Jawab Package

-   `handlers` --- mengatur navigasi menu dan menghubungkan pilihan
    pengguna dengan view yang sesuai.
-   `models` --- merepresentasikan objek dan data aplikasi, seperti
    mobil, penyewaan, dan permintaan penyewaan.
-   `services` --- menangani operasi dan aturan bisnis untuk data mobil
    serta transaksi penyewaan.
-   `utils` --- menyediakan utilitas untuk input/output konsol dan
    pemformatan mata uang.
-   `views` --- menampilkan antarmuka CLI dan menangani interaksi
    pengguna pada setiap menu.
