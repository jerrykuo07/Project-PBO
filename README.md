# 🐾 Pet Simulator (Virtual Pet PBO)

Aplikasi simulasi hewan peliharaan virtual berbasis konsol (*Command Line Interface*) yang dibangun menggunakan bahasa pemrograman **Java**. Proyek ini mengimplementasikan konsep dasar Pemrograman Berorientasi Objek (PBO), khususnya **Inheritance** dan **Polymorphism**.

---

## ✨ Fitur Utama
* **Pemilihan Hewan Peliharaan:** Pengguna dapat memilih untuk memelihara **Kucing** atau **Anjing** serta memberinya nama.
* **Karakteristik Unik (*Polymorphism*):**
  * **Kucing:** Mendapatkan bonus kenyang dan kebahagiaan ekstra saat diberi makan *Susu*, lebih cepat lelah saat bermain, serta memulihkan energi lebih cepat saat beristirahat.
  * **Anjing:** Memiliki karakteristik perilaku, suara, dan pengelolaan energi yang berbeda dari Kucing.
* **Interaksi Lengkap:** Mendukung berbagai aktivitas seperti melihat status hewan, memberi makan, mengajak bermain, beristirahat, hingga mendengarkan suara khas hewan peliharaan.

---

## 📁 Struktur Direktori
Struktur proyek telah diorganisir menggunakan sistem *package* Java agar kode lebih modular dan mudah dikelola:

```text
New Project PBO/
├── Main/
│   └── Main.java          # Entry point aplikasi dan alur menu utama
├── Model/
│   ├── Pet.java           # Parent class (Superclass) entitas hewan peliharaan
│   ├── Kucing.java        # Subclass yang mewarisi sifat dari Pet
│   └── Anjing.java        # Subclass yang mewarisi sifat dari Pet
├── Util/
│   └── Function.java      # Class pembantu untuk tampilan menu dan utilitas logika
├── .gitignore             # Konfigurasi untuk mengabaikan file kompilasi (.class)
└── README.md              # Dokumentasi proyek
```

---

## 🚀 Cara Menjalankan Program

1. **Clone repositori ini:**
   ```bash
   git clone https://github.com/username-anda/nama-repositori-anda.git
   cd nama-repositori-anda
   ```

2. **Kompilasi kode sumber Java:**
   ```bash
   javac Main/Main.java Model/*.java Util/*.java
   ```

3. **Jalankan program:**
   ```bash
   java Main.Main
   ```
   *(Atau langsung buka proyek ini di **VS Code** / **IntelliJ IDEA**, buka file `Main/Main.java`, lalu klik tombol **Run**).*

---

## 🛠️ Teknologi yang Digunakan
* **Bahasa Pemrograman:** Java (JDK 8 atau versi lebih baru)
* **Editor:** Visual Studio Code