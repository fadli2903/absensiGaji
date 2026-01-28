# Aplikasi Absensi dan Gaji Karyawan

Aplikasi berbasis console (teks) untuk mengelola data karyawan, absensi, dan perhitungan gaji dengan menerapkan konsep Pemrograman Berorientasi Objek (OOP).

## Tujuan

Tujuan pembuatan aplikasi ini adalah:

1. Menerapkan konsep OOP dalam aplikasi nyata
2. Membuat sistem absensi dan gaji karyawan berbasis teks
3. Menggunakan abstract class, inheritance, interface, polymorphism, enum, wrapper class, file handling, dan relasi class

## Ruang Lingkup

Aplikasi ini mencakup:

1. Pengelolaan data karyawan (tambah, tampil, cari, ubah, hapus)
2. Pencatatan absensi karyawan
3. Perhitungan gaji berdasarkan jenis karyawan
4. Penyimpanan data ke file
5. Menu berbasis teks yang interaktif

## Konsep OOP yang Digunakan

1. **Encapsulation**: Penggunaan atribut private dan method akses (getter/setter)
2. **Inheritance**: Pewarisan dari superclass ke subclass
3. **Polymorphism**: Method yang sama dengan perilaku berbeda (method overriding)
4. **Abstract Class**: Class yang memiliki method abstract
5. **Interface**: Kontrak method yang harus diimplementasi
6. **Enum**: Tipe data khusus berisi konstanta
7. **Wrapper Class**: Class pembungkus tipe data primitif
8. **File Handling**: Penyimpanan dan pembacaan data ke file
9. **Relasi Class**: Association antara class Absensi dan Karyawan

## Struktur Program

### Class Utama
- **MainApp**: Class main yang mengatur alur program dan menu

### Class Domain
- **Karyawan** (Abstract Class): Superclass untuk semua jenis karyawan
  - **KaryawanTetap**: Subclass untuk karyawan tetap
  - **KaryawanKontrak**: Subclass untuk karyawan kontrak

### Interface
- **Penggajian**: Interface yang berisi kontrak method untuk perhitungan gaji

### Enum
- **StatusHadir**: Enum untuk status kehadiran (HADIR, SAKIT, TANPA_KETERANGAN)

### Class Relasi
- **Absensi**: Class yang memiliki relasi Association dengan Karyawan

### Class Utility
- **FileHelper**: Class untuk menangani operasi file (menyimpan dan membaca data)

## Fitur Menu

1. **Tambah Data**: Menambah data karyawan baru (Tetap/Kontrak)
2. **Tampilkan Data**: Menampilkan semua data karyawan
3. **Cari Data**: Mencari karyawan berdasarkan ID
4. **Ubah Data**: Mengubah data karyawan yang sudah ada
5. **Cek Status Data**: 
   - Catat absensi
   - Lihat status absensi dari memory
   - Lihat status absensi dari file
6. **Hapus Data**: Menghapus data karyawan
7. **Keluar**: Keluar dari aplikasi

## Cara Menjalankan

1. Compile semua file Java:
   ```
   javac *.java
   ```

2. Jalankan aplikasi:
   ```
   java MainApp
   ```

## Catatan

- Data absensi disimpan dalam file `absensi.txt`
- Setiap class domain memiliki minimal 3 atribut private
- Semua atribut diakses melalui getter/setter (enkapsulasi)
- Program menggunakan komentar JavaDoc untuk dokumentasi


## mahasiswa
Nama: Fadli Septian Sutaryana  
NIM: 24552011314
