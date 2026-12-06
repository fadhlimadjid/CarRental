# Sistem Manajemen Penyewaan Mobil

Aplikasi berbasis Java yang dibuat untuk memenuhi tugas mata kuliah Pemrograman Berorientasi Objek (PBO).

Aplikasi ini digunakan untuk mengelola proses penyewaan mobil melalui antarmuka Command Line Interface (CLI).

## Fitur

- Melihat katalog mobil dan tarif sewa.
- Melakukan penyewaan mobil.
- Memproses pengembalian mobil.
- Melihat riwayat penyewaan.

## Teknologi

- Java
- Object-Oriented Programming (OOP)
- Java Collections (`ArrayList`)

## Persyaratan

- JDK 19 atau lebih baru.
- GNU Make.

## Menjalankan Aplikasi

Jalankan perintah berikut dari direktori utama project:

```bash
make run
```

Perintah lainnya:

```bash
make build  # Kompilasi aplikasi
make clean  # Menghapus hasil kompilasi
```

Data mobil dan transaksi penyewaan disimpan sementara di dalam memori selama aplikasi berjalan.

## Struktur Project

```text
src/
├── handlers/
├── models/
├── services/
├── utils/
├── views/
└── Main.java

dist/       # Hasil kompilasi
Makefile
README.md
```