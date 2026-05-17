# To-Do List MVC

Aplikasi To-Do List sederhana berbasis antarmuka grafis desktop yang dibangun menggunakan bahasa pemrograman Java dengan arsitektur **Model-View-Controller (MVC)**. Aplikasi ini dirancang untuk memudahkan pengguna dalam mencatat, melacak, dan mengelola aktivitas harian.

## Fitur Utama
- **Tambah Tugas**: Menambahkan tugas baru beserta deskripsi singkat melalui *form* input yang intuitif.
- **Tandai Selesai / Belum Selesai**: Mengubah status tugas secara instan dengan mencentang kotak (*checkbox*) langsung di dalam tabel.
- **Hapus Tugas**: Menghapus tugas yang salah input atau tidak lagi relevan menggunakan tombol "Delete Selected Task".
- **Tabel Interaktif**: Seluruh tugas ditampilkan dalam daftar berbentuk tabel rapi berbasis `JTable` (hanya bisa diedit pada bagian status/centang).

## Teknologi yang Digunakan
- **Bahasa Pemrograman**: Java SE
- **Library Antarmuka (GUI)**: Java Swing (`JFrame`, `JTable`, `JPanel`, dll.)
- **Pola Arsitektur**: Model-View-Controller (MVC)
- **Tata Letak (*Layout*)**: `BorderLayout` dan `GridLayout` untuk antarmuka yang sangat kokoh (bebas dari kerusakan rasio layar/kesalahan penempatan visual).

## Struktur Proyek

Aplikasi ini dipecah ke dalam struktur *package* yang secara kaku menerapkan prinsip *separation of concerns* (MVC):

```text
todolist/
├── model/
│   ├── Task.java           # Struktur/Cetakan entitas data tunggal (id, judul, deskripsi, status)
│   └── TaskModel.java      # Pengelola/Kolektor data (tambah data, perbarui status, hapus)
├── view/
│   └── TaskView.java       # Antarmuka pengguna visual secara keseluruhan
├── controller/
│   └── TaskController.java # Otak yang menjembatani aksi dari View (klik tombol/centang) ke perubahan Model
├── Main.java               # Kelas eksekusi utama yang menampilkan GUI
├── ModelUnitTester.java    # Kelas pengujian (unit testing) internal khusus untuk pengolahan Model
└── class_diagram.mmd       # Skema desain relasi diagram kelas aplikasi (Mermaid format)
```

## Cara Menjalankan

### Persiapan dan Kompilasi
1. Pastikan komputer Anda telah terinstal **Java Development Kit (JDK)**.
2. Buka terminal atau *command prompt*, lalu posisikan direktori ke *root folder* proyek Anda (tempat bernaungnya folder `todolist`).
3. Kompilasi seluruh kode program dan letakkan hasilnya di sebuah direktori kompilasi, contohnya folder `bin` (pastikan foldernya sudah dibuat sebelumnya):
   ```bash
   mkdir -p bin
   javac -d bin todolist/model/*.java todolist/view/*.java todolist/controller/*.java todolist/*.java
   ```

### Menjalankan Aplikasi (Antarmuka GUI)
Setelah proses kompilasi sukses, jalankan kelas utama untuk memunculkan antarmuka visualnya:
```bash
java -cp bin Main
```

### Menjalankan Pengujian Unit (Mode Teks/Console)
Aplikasi ini sudah dipaketkan dengan unit tester bawaan untuk memvalidasi fungsi `TaskModel`. Untuk menjalankan pengujian tanpa antarmuka visual, ketikkan perintah berikut:
```bash
java -ea -cp bin ModelUnitTester
```
*(Catatan: argumen `-ea` wajib disertakan agar Java mengaktifkan validasi `assert` yang ada di dalam skrip `ModelUnitTester.java`).*
