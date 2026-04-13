# Laporan Modul 3: Review 4 Pillar OOP Menggunakan Java
*Mata Kuliah:* Praktikum design pattern  
*Nama:* Nadila Zulfi    
*NIM:* 2024573010007
*Kelas:* TI 2A
## 1. Abstrak
Abstrak—Praktikum ini membahas penerapan konsep function dalam bahasa pemrograman C untuk membantu memecah permasalahan besar menjadi bagian yang lebih kecil dan mudah dikelola. Function memungkinkan kode program menjadi lebih terstruktur, mudah dipahami, serta dapat digunakan kembali dalam berbagai bagian program. Pada praktikum ini juga dipelajari penggunaan beberapa fungsi dari library standar, seperti library math.h yang menyediakan fungsi matematika seperti perhitungan pangkat, akar, dan fungsi trigonometri. Selain itu, dibahas pula konsep definisi function, pemanggilan function, serta penggunaan pernyataan return yang berfungsi untuk mengembalikan nilai dari sebuah function ke program utama. Melalui kegiatan praktikum, mahasiswa diminta membuat program sederhana untuk mengelola data karyawan baru dengan menerima input berupa nama, pengalaman kerja, dan nilai performa. Program kemudian menghitung nilai Employment Score dan menentukan grade karyawan berdasarkan kriteria tertentu. Dengan praktikum ini diharapkan mahasiswa dapat memahami konsep modularitas dalam pemrograman serta mampu menerapkan function untuk membuat program yang lebih efektif dan terorganisasi.
### 2.  Tujuan
1. Memahami konsep dasar OOP: Class, Object, Encapsulation, Inheritance, Polymorphism, dan Abstraction.
2. Mampu membuat program sederhana menggunakan konsep OOP.
3. Menerapkan prinsip- prinsip OOP dalam menyelesaikan masalah pemrograman.
### 3. Bagian 1 - Pengenalan OOP dan Class-Object
OOP (Object-Oriented Programming) adalah paradigma pemrograman yang menggunakan "objek" untuk merepresentasikan data dan metode yang beroperasi pada data tersebut. Konsep dasar OOP:
1. Class: Blueprint atau template untuk membuat objek.
2. Object: Instance dari class yang memiliki atribut dan metode.
### 4.Langkah Praktikum
1. Buka project pada praktikum sebelumnya menggunakan intellij IDEA
2. Buat sebuah package baru di dalam folder src dengan cara klik kanan pada folder src kemudian pilih New -> Package. Beri nama praktikum_3
3. Buat Sebuah package baru lagi didalam package praktikum_3 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_1
4. Kemudian buat sebuah class baru dengan nama Mahasiswa dan isikan kode berikut:

```java
package praktikum_3.bagian_1;

public class Mahasiswa {
    // Atribut
    String nama;
    int umur;

    // Metode
    void displayInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);

    }
}
```
5. Selanjutnya, buat sebuah class baru dengan nama Main dan isikan kode berikut:

```java
package praktikum_3.bagian_1;

public class Main {
    public static void main(String[] args) {
        // Membuat objek
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.nama = "Budi";
        mhs1.umur = 20;

        // Memanggil metode
        mhs1.displayInfo();
    }
}
```
6. Jalankan dan lihat hasilnya.
![outputmain](./gambar/outputmain.png)
### 7.   Latihan
1. Buat class Buku dengan atribut judul, penulis, dan tahunTerbit.
2. Buat objek dari class Buku dan tampilkan informasinya.

```java
package praktikum_3.bagian_1.latihan;

public class ClassBuku {

    String judul;
    String penulis;
    int tahunTerbit;

    public ClassBuku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("Judul Buku   : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
    }

    public static void main(String[] args) {

        ClassBuku buku1 = new ClassBuku("Pemrograman Java", "Budi Santoso", 2022);
        buku1.tampilkanInfo();
    }
}
```
![classbuku](./gambar/classbuku.png)
### 8. Bagian 2 - Encapsulation (Enkapsulasi)
   Encapsulation adalah konsep menyembunyikan detail internal objek dan hanya mengekspos fungsionalitas yang diperlukan. Ini dilakukan dengan menggunakan access modifier (private, public, protected) dan getter-setter. 
### 9.  Langkah Praktikum
1. Buat Sebuah package baru lagi didalam package praktikum_3 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_2
2. Kemudian buat sebuah class baru dengan nama Mahasiswa dan isikan kode berikut:

```java
package praktikum_3.bagian_2;

public class Mahasiswa {
    // Atribut private
    private String nama;
    private int umur;

    // Getter dan Setter
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }
}

```
3. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:

```java
package praktikum_3.bagian_2;

public class Main {
    public static void Main(String[] args) {

        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.setNama("Budi");
        mhs1.setUmur(20);

        System.out.println("Nama: " + mhs1.getNama());
        System.out.println("Umur: " + mhs1.getUmur());

    }
}

```

### 10. Latihan
1. Buat class Motor dengan atribut merk dan tahun yang dienkapsulasi.  
2. Buat getter dan setter untuk atribut tersebut.

```java
package praktikum_3.bagian_2.latihan;

public class ClassMotor {

    private String merk;
    private int tahun;

    // Setter
    public void setMerk(String merk) {
        this.merk = merk;
    }

    public void setTahun(int tahun) {
        this.tahun = tahun;
    }

    // Getter
    public String getMerk() {
        return merk;
    }

    public int getTahun() {
        return tahun;
    }

    public static void main(String[] args) {

        ClassMotor motor1 = new ClassMotor();

        motor1.setMerk("Yamaha");
        motor1.setTahun(2023);

        System.out.println("Merk Motor  : " + motor1.getMerk());
        System.out.println("Tahun Motor : " + motor1.getTahun());
    }
}
```
![classmotor](./gambar/classmotor.png)
### 12. Bagian 3 - Inheritance (Pewarisan) dan Composition (Komposisi)
Dalam pemrograman berorientasi objek (OOP), Inheritance dan Composition adalah dua konsep penting yang digunakan untuk membangun hubungan antara class. Meskipun keduanya memiliki tujuan yang sama, yaitu mempromosikan reuseability (penggunaan kembali kode) dan modularitas, mereka memiliki pendekatan yang berbeda. Berikut adalah penjelasan lengkap tentang Composition dan perbandingannya dengan Inheritance.
### 13. Langkah Praktikum
1. Buat Sebuah package baru lagi didalam package praktikum_3 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_3
2. Buat package baru di dalam bagian_3 dan beri nama pewarisan
3. Kemudian buat sebuah class baru dengan nama Kendaraan dan isikan kode berikut:

```java
package praktikum_3.bagian_3.pewarisan;

class Kendaraan {
    String merk;
    int tahun;

    void displayInfo() {
        System.out.println("Merk: " + merk);
        System.out.println("Tahun: " + tahun);
    }
}
```
4. Kemudian buat sebuah class baru dengan nama Mobil dan isikan kode berikut:

```java
package praktikum_3.bagian_3.pewarisan;

class Mobil extends Kendaraan {
    int jumlahPintu;

    void displayInfoMobil() {
        displayInfo(); // Memanggil metode dari superclass
        System.out.println("Jumlah Pintu: " + jumlahPintu);
    }
}
```
5. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:

```java
package praktikum_3.bagian_3.pewarisan;

public class Main {
    public static void main(String[] args) {
        Mobil mobil1 = new Mobil();
        mobil1.merk = "Toyota";
        mobil1.tahun = 2021;
        mobil1.jumlahPintu = 4;

        mobil1.displayInfoMobil();
    }
}
```
6. Jalankan program dan lihat hasilnya.
![outputmain](./gambar/outputmain.png)
### 14. Langkah Praktikum
1. Buat package baru di dalam bagian_3 dan beri nama komposisi
2. Kemudian buat sebuah class baru dengan nama Mesin dan isikan kode berikut:

```java
package praktikum_3.bagian_3.komposisi;

class Mesin {
    void hidupkan() {
        System.out.println("Mesin menyala.");
    }

    void matikan() {
        System.out.println("Mesin dimatikan.");
    }
}
```
3. Kemudian buat sebuah class baru dengan nama Mobil dan isikan kode berikut:

```java
package praktikum_3.bagian_3.komposisi;

class Mobil {
    private final Mesin mesin; // Composition

    public Mobil() {
        this.mesin = new Mesin(); // Membuat objek Mesin
    }

    void mulai() {
        mesin.hidupkan();
        System.out.println("Mobil siap digunakan.");
    }

    void berhenti() {
        mesin.matikan();
        System.out.println("Mobil berhenti.");
    }
}
```
4. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:

```java
package praktikum_3.bagian_3.komposisi;

public class Main {
    public static void main(String[] args) {
        Mobil mobil = new Mobil();
        mobil.mulai();
        mobil.berhenti();
    }
}
```
5. Jalankan program dan lihat hasilnya.
![ouputkomposisi](./gambar/outputkomposisi.png)
### 15. Langkah Praktikum
1. Di dalam package bagian_3, buat sebuah class baru dan beri nama Main dan isikan kode berikut:

```java
package praktikum_3.bagian_3;

// Class untuk Composition
class Mesin {
    void hidupkan() {
        System.out.println("Mesin menyala.");
    }

    void matikan() {
        System.out.println("Mesin dimatikan.");
    }
}

// Superclass untuk Inheritance
class Kendaraan {
    void bergerak() {
        System.out.println("Kendaraan sedang bergerak.");
    }
}

// Subclass
class Mobil extends Kendaraan {
    private Mesin mesin;

    public Mobil() {
        this.mesin = new Mesin();
    }

    void mulai() {
        mesin.hidupkan();
        System.out.println("Mobil siap digunakan.");
    }

    void berhenti() {
        mesin.matikan();
        System.out.println("Mobil berhenti.");
    }
}

// Class utama (HANYA SATU)
public class Main {
    public static void main(String[] args) {
        Mobil mobil = new Mobil();
        mobil.mulai();
        mobil.bergerak();
        mobil.berhenti();
    }
}
```
2. Jalankan dan lihat hasilnya.
![outputpewarisan](./gambar/outputpewarisan.png)
![outputkomposisi](./gambar/outputkomposisi.png)
### 16. Latihan
1. Buat class Laptop yang memiliki komponen Processor dan RAM (gunakan composition).
2. Buat class Processor dengan metode jalankan().
3. Buat class RAM dengan metode baca() dan tulis().
4. Implementasikan class Laptop yang menggunakan objek Processor dan RAM.
![ouputlatihan3](./gambar/outputlatihan3.png)

### 17. Bagian 4 - Polymorphism (Polimorfisme)
Polymorphism memungkinkan objek untuk memiliki banyak bentuk. Ini dapat dicapai melalui method overriding (mengganti metode di subclass) dan method overloading (beberapa metode dengan nama sama tetapi parameter berbeda).
#### Method Overriding
Method overriding terjadi ketika subclass (class anak) menyediakan implementasi spesifik untuk method yang sudah didefinisikan di superclass (class induk). Method overriding digunakan untuk mengubah atau memperluas perilaku method yang diwarisi dari superclass. Method yang di-override harus memiliki nama, parameter, dan return type yang sama dengan method di superclass.
### 18.  Langkah Praktikum
1. Buat Sebuah package baru lagi didalam package praktikum_3 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_4
2. Kemudian buat sebuah package baru di dalam bagian_4 dan beri nama overriding
3. Kemudian buat sebuah class baru dengan nama Hewan dan isikan kode berikut:

```java
package praktikum_3.bagian_4.overriding;

class Hewan {
    void bersuara() {
        System.out.println("Hewan bersuara.");
    }
}
```
4. Kemudian buat sebuah class baru dengan nama Kucing dan isikan kode berikut:

```java
package praktikum_3.bagian_4.overriding;

class Kucing extends Hewan {
    @Override
    void bersuara() {
        System.out.println("Meong!");
    }
}
```
5. Kemudian buat sebuah class baru dengan nama Anjing dan isikan kode berikut:

```java
package praktikum_3.bagian_4.overriding;

class Anjing extends Hewan {
    @Override
    void bersuara() {
        System.out.println("Guk Guk!");
    }
}
```
6. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:

```java
package praktikum_3.bagian_4.overriding;

public class Main {
    public static void main(String[] args) {
        Hewan hewan1 = new Kucing(); // Polymorphism
        Hewan hewan2 = new Anjing(); // Polymorphism

        hewan1.bersuara(); // Output: Meong!
        hewan2.bersuara(); // Output: Guk Guk!
    }
}
```
7. Jalankan program untuk melihat hasilnya.
![ouputoveriding](./gambar/outputoveriding.png)
### 19. Method Overloading
Method overloading terjadi ketika sebuah class memiliki beberapa method dengan nama yang sama tetapi parameter yang berbeda (baik jumlah atau tipe parameternya). Method overloading digunakan untuk meningkatkan fleksibilitas dengan menyediakan beberapa cara untuk memanggil method yang sama.
### 20. Langkah Praktikum
1. Buat sebuah package baru di dalam bagian_4 dan beri nama overloading
2. Kemudian buat sebuah class baru dengan nama Kalkulator dan isikan kode berikut:

```java
package praktikum_3.bagian_4.overloading;

class Kalkulator {
    // Method overloading: penjumlahan dua bilangan bulat
    int tambah(int a, int b) {
        return a + b;
    }

    // Method overloading: penjumlahan tiga bilangan bulat
    int tambah(int a, int b, int c) {
        return a + b + c;
    }

    // Method overloading: penjumlahan dua bilangan desimal
    double tambah(double a, double b) {
        return a + b;
    }
}
```
3. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:

```java
package praktikum_3.bagian_4.overloading;

public class Main {
    public static void main(String[] args) {
        Kalkulator kalkulator = new Kalkulator();

        System.out.println("Hasil 1: " + kalkulator.tambah(5, 10));      // Output: 15
        System.out.println("Hasil 2: " + kalkulator.tambah(5, 10, 15));  // Output: 30
        System.out.println("Hasil 3: " + kalkulator.tambah(3.5, 2.5));   // Output: 6.0
    }
}
```
4. Jalankan program untuk melihat hasilnya.
![outputoverloading](./gambar/outputoverloadig.png)
### 21.Latihan 1: Overriding
1. Buat class BangunDatar dengan method hitungLuas()    
2.  Buat subclass Persegi dan Lingkaran yang meng-override method hitungLuas(). 
3. Implementasikan method hitungLuas() di masing-masing subclass.
![outputoveridding](./gambar/outputoveridding.png)
### 27 .latihan 2:Overloading
1. Buat class Matematika dengan method tambah() yang dapat menerima 2 atau 3 parameter bertipe int.
2. Tambahkan method tambah() yang menerima 2 parameter bertipe double.
![outputmatematika](./gambar/outputmatematika.png)
### 28. Bagian 5 - Abstraction (Abstraksi) | Abstract Class dan Interface
Pada konsep OOP (Object-Oriented Programming), Abstraction adalah salah satu dari empat pilar utama (bersama Encapsulation, Inheritance, dan Polymorphism). Abstraction memungkinkan kita untuk menyembunyikan detail implementasi dan hanya menampilkan fungsionalitas yang diperlukan kepada pengguna. Di Java, abstraction dapat diimplementasikan menggunakan Abstract Class dan Interface.
#### 29. Langkah Praktikum
1. Buat Sebuah package baru lagi didalam package praktikum_3 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_5
2. Buat sebuah package baru di dalam bagian_5 dan beri nama abstrak.
3. Kemudian buat sebuah class baru di dalam abtrak dengan nama Hewan dan isikan kode berikut:

```java
package praktikum_3.bagian_5.abstrak;

abstract class Hewan {
    // Atribut
    String nama;

    // Method konkret
    void makan() {
        System.out.println(nama + " sedang makan.");
    }

    // Method abstrak
    abstract void bersuara();
}
```
4. Kemudian buat sebuah class baru di dalam abtrak dengan nama Kucing dan isikan kode berikut:

```java
package praktikum_3.bagian_5.abstrak;

// Subclass dari abstract class
class Kucing extends Hewan {
    @Override
    void bersuara() {
        System.out.println("Meong!");
    }
}
```
5. Kemudian buat sebuah class baru di dalam abtrak dengan nama Anjing dan isikan kode berikut:

```java
package praktikum_3.bagian_5.abstrak;

class Anjing extends Hewan {
    @Override
    void bersuara() {
        System.out.println("Guk Guk!");
    }
}
```
6. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:

```java
package praktikum_3.bagian_5.abstrak;

public class Main {
    public static void main(String[] args) {
        Hewan kucing = new Kucing();
        kucing.nama = "Kitty";
        kucing.makan();     // Method konkret dari abstract class
        kucing.bersuara();  // Method abstrak yang di-override

        Hewan anjing = new Anjing();
        anjing.nama = "Doggy";
        anjing.makan();     // Method konkret dari abstract class
        anjing.bersuara();  // Method abstrak yang di-override
    }
}
```
![outputabstrak](./gambar/ourputabstrak.png)
#### 22. Langkah Praktikum
1. Buat sebuah package baru di dalam bagian_5 dan beri nama antarmuka.
2. Kemudian buat sebuah interface baru di dalam antarmuka dengan nama Bergerak dan isikan kode berikut:

```java
package praktikum_3.bagian_5.antarmuka;

// Interface
interface Bergerak {
    // Method abstrak
    void bergerak();

    // Method default (Java 8+)
    default void berhenti() {
        System.out.println("Berhenti bergerak.");
    }

    // Method static (Java 8+)
    static void info() {
        System.out.println("Ini adalah interface Bergerak.");
    }
}

```
3. Kemudian buat sebuah class baru di dalam antarmuka dengan nama Mobil dan isikan kode berikut:

```java
package praktikum_3.bagian_5.antarmuka;

class Mobil implements Bergerak {
    @Override
    public void bergerak() {
        System.out.println("Mobil sedang melaju.");
    }
}
```
4. Kemudian buat sebuah class baru di dalam antarmuka dengan nama Pesawat dan isikan kode berikut:

```java
package praktikum_3.bagian_5.antarmuka;

class Pesawat implements Bergerak {
    @Override
    public void bergerak() {
        System.out.println("Pesawat sedang terbang.");
    }
}
```
5. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:

```java
package praktikum_3.bagian_5.antarmuka;

public class Main {
    public static void main(String[] args) {
        Bergerak mobil = new Mobil();
        mobil.bergerak();  // Method dari interface
        mobil.berhenti();  // Method default dari interface

        Bergerak pesawat = new Pesawat();
        pesawat.bergerak();  // Method dari interface
        pesawat.berhenti();  // Method default dari interface

        Bergerak.info();     // Method static dari interface
    }
}
```
5. Jalankan program untuk melihat hasilnya.
![outputantarmuka](./gambar/outputantarmuka.png)
#### 23.Langkah Praktikum
1. Didalam package bagian_5, buatlah sebuah class baru dan beri nama Main dan isikan kode berikut:

```java
package praktikum_3.bagian_5;

interface Terbang {
    void terbang();
}

// Abstract Class
abstract class Hewan {
    String nama;

    abstract void bersuara();
}

// Class yang mewarisi abstract class dan mengimplementasikan interface
class Burung extends Hewan implements Terbang {
    @Override
    void bersuara() {
        System.out.println("Kicau kicau!");
    }

    @Override
    public void terbang() {
        System.out.println(nama + " sedang terbang.");
    }
}

public class Main {
    public static void main(String[] args) {
        Burung burung = new Burung();
        burung.nama = "Merpati";
        burung.bersuara();
        burung.terbang();
    }
}
```
2. Jalankan program untuk melihat hasilnya.
![outputmain5](./gambar/outputmain5.png)
### Latihan
1. Buat sebuah interface Berenang dengan method berenang().
2. Buat abstract class HewanAir dengan atribut nama dan method abstrak makan().
3. Buat class Ikan yang mewarisi HewanAir dan mengimplementasikan Berenang.
4. Implementasikan method berenang() dan makan() di class Ikan.
![latihan5](./gambar/latihan5.png)
### 24.  Bagian 6 - Aplikasi Console Pemesanan Tiket Sederhana
Berikut adalah contoh aplikasi console pemesanan tiket untuk sebuah konferensi yang mengimplementasikan seluruh konsep OOP (Class, Object, Encapsulation, Inheritance, Polymorphism, dan Abstraction). Aplikasi ini memiliki fitur lengkap seperti:
1. Menampilkan daftar tiket yang tersedia.
2. Memesan tiket.
3. Melihat detail pesanan.
4. Membatalkan pesanan.
5. Menghitung total harga.
6. Menerapkan diskon berdasarkan jenis tiket
#### 25. Langkah Praktikum
1. Buat Sebuah package baru lagi didalam package praktikum_3 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_6
2. Kemudian buat sebuah class baru dengan nama Tiket dan isikan kode berikut:

```java
package praktikum_3.bagian_6;

abstract class Tiket {
    private final String jenis;
    private final double harga;

    public Tiket(String jenis, double harga) {
        this.jenis = jenis;
        this.harga = harga;
    }

    public String getJenis() {
        return jenis;
    }

    public double getHarga() {
        return harga;
    }

    // Abstract method untuk menghitung diskon
    public abstract double hitungDiskon();
}
```
3. Kemudian buat sebuah class baru dengan nama TiketReguler dan isikan kode berikut:

```java
package praktikum_3.bagian_6;

class TiketReguler extends Tiket {
    public TiketReguler() {
        super("Reguler", 100000); // Harga tiket reguler
    }

    @Override
    public double hitungDiskon() {
        return 0; // Tidak ada diskon untuk tiket reguler
    }
}
```
4. Kemudian buat sebuah class baru dengan nama TiketVIP dan isikan kode berikut:

```java
package praktikum_3.bagian_6;

class TiketVIP extends Tiket {
    public TiketVIP() {
        super("VIP", 250000); // Harga tiket VIP
    }

    @Override
    public double hitungDiskon() {
        return 0.1 * getHarga(); // Diskon 10% untuk tiket VIP
    }
}
```
5. Kemudian buat sebuah class baru dengan nama Pesanan dan isikan kode berikut:

```java
package praktikum_3.bagian_6;

class Pesanan {
    private final String namaPemesan;
    private final Tiket tiket;
    private final int jumlah;

    public Pesanan(String namaPemesan, Tiket tiket, int jumlah) {
        this.namaPemesan = namaPemesan;
        this.tiket = tiket;
        this.jumlah = jumlah;
    }

    public String getNamaPemesan() {
        return namaPemesan;
    }

    public Tiket getTiket() {
        return tiket;
    }

    public int getJumlah() {
        return jumlah;
    }

    // Menghitung total harga setelah diskon
    public double hitungTotal() {
        double total = tiket.getHarga() * jumlah;
        double diskon = tiket.hitungDiskon() * jumlah;
        return total - diskon;
    }

    // Menampilkan detail pesanan
    public void displayDetail() {
        System.out.println("\nDetail Pesanan:");
        System.out.println("Nama Pemesan: " + namaPemesan);
        System.out.println("Jenis Tiket: " + tiket.getJenis());
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Total Harga: Rp" + hitungTotal());
    }
}
```
6. Kemudian buat sebuah class baru dengan nama KonferensiApp dan isikan kode berikut:

```java
package praktikum_3.bagian_6;

import java.util.ArrayList;
import java.util.Scanner;

public class KonferensiApp {

    private static final ArrayList<Pesanan> daftarPesanan = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== Aplikasi Pemesanan Tiket Konferensi ===");
            System.out.println("1. Lihat Daftar Tiket");
            System.out.println("2. Pesan Tiket");
            System.out.println("3. Lihat Detail Pesanan");
            System.out.println("4. Batalkan Pesanan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    lihatDaftarTiket();
                    break;

                case 2:
                    pesanTiket();
                    break;

                case 3:
                    lihatDetailPesanan();
                    break;

                case 4:
                    batalkanPesanan();
                    break;

                case 5:
                    System.out.println("Terima kasih telah menggunakan aplikasi ini.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }

    // Method menampilkan daftar tiket
    private static void lihatDaftarTiket() {
        System.out.println("\nDaftar Tiket:");
        System.out.println("1. Tiket Reguler - Rp100.000");
        System.out.println("2. Tiket VIP - Rp250.000 (Diskon 10%)");
    }

    // Method memesan tiket
    private static void pesanTiket() {

        System.out.print("\nMasukkan nama pemesan: ");
        String namaPemesan = scanner.nextLine();

        System.out.print("Pilih jenis tiket (1: Reguler, 2: VIP): ");
        int jenisTiket = scanner.nextInt();

        System.out.print("Masukkan jumlah tiket: ");
        int jumlah = scanner.nextInt();

        Tiket tiket = null;

        switch (jenisTiket) {
            case 1:
                tiket = new TiketReguler();
                break;

            case 2:
                tiket = new TiketVIP();
                break;

            default:
                System.out.println("Jenis tiket tidak valid.");
                return;
        }

        Pesanan pesanan = new Pesanan(namaPemesan, tiket, jumlah);
        daftarPesanan.add(pesanan);

        System.out.println("Pesanan berhasil dibuat!");
        pesanan.displayDetail();
    }

    // Method melihat detail pesanan
    private static void lihatDetailPesanan() {

        if (isNoPesanan()) return;

        System.out.print("Pilih nomor pesanan: ");
        int nomorPesanan = scanner.nextInt();

        if (nomorPesanan > 0 && nomorPesanan <= daftarPesanan.size()) {
            daftarPesanan.get(nomorPesanan - 1).displayDetail();
        } else {
            System.out.println("Nomor pesanan tidak valid.");
        }
    }

    // Method membatalkan pesanan
    private static void batalkanPesanan() {

        if (isNoPesanan()) return;

        System.out.print("Masukkan nomor pesanan yang ingin dibatalkan: ");
        int nomorPesanan = scanner.nextInt();

        if (nomorPesanan > 0 && nomorPesanan <= daftarPesanan.size()) {
            daftarPesanan.remove(nomorPesanan - 1);
            System.out.println("Pesanan berhasil dibatalkan.");
        } else {
            System.out.println("Nomor pesanan tidak valid.");
        }
    }

    // Method mengecek apakah ada pesanan
    private static boolean isNoPesanan() {
        if (daftarPesanan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return true;
        }
        return false;
    }
}
```
7.Jalankan program untuk melihat hasilnya.
![outputbagian6](./gambar/outputbagian6.png)
### 35.Analisa Dan Pembahasan
Pada praktikum ini dilakukan implementasi konsep Object-Oriented Programming (OOP) dalam bahasa Java dengan menggunakan interface, abstract class, inheritance, dan implementasi method. Interface Berenang digunakan untuk mendefinisikan perilaku berenang melalui method berenang() tanpa isi, sehingga setiap class yang mengimplementasikannya wajib menyediakan implementasi method tersebut. Abstract class HewanAir berfungsi sebagai class dasar yang memiliki atribut nama serta method abstrak makan(), yang harus diimplementasikan oleh subclass. Class Ikan merupakan turunan dari HewanAir dan juga mengimplementasikan interface Berenang, sehingga class ini harus mengimplementasikan kedua method yaitu makan() dan berenang(). Pada implementasinya, method tersebut digunakan untuk menampilkan aktivitas ikan seperti berenang dan makan dengan memanfaatkan atribut nama. Penggunaan inheritance memungkinkan class Ikan mewarisi atribut dari HewanAir, sehingga mengurangi duplikasi kode, sedangkan interface memberikan fleksibilitas dalam mendefinisikan perilaku yang dapat digunakan oleh berbagai class. Dengan demikian, program menjadi lebih terstruktur, modular, dan mudah dikembangkan, serta mencerminkan konsep polymorphism dalam OOP.
### 36. Kesimpulan
Berdasarkan praktikum yang telah dilakukan, dapat disimpulkan bahwa penerapan konsep Object-Oriented Programming (OOP) seperti interface, abstract class, dan inheritance sangat membantu dalam membangun program yang terstruktur dan mudah dikembangkan. Interface digunakan untuk mendefinisikan perilaku, sedangkan abstract class berfungsi sebagai dasar bagi subclass untuk mengimplementasikan method tertentu. Melalui class Ikan, terlihat bahwa satu class dapat mewarisi sifat dari class lain sekaligus mengimplementasikan interface, sehingga mencerminkan konsep polymorphism. Dengan demikian, penggunaan konsep OOP membuat kode program menjadi lebih rapi, efisien, dan fleksibel untuk pengembangan selanjutnya.
### 37.Referensi
1. https://hackmd.io/@mohdrzu/rk5sz2X21l
2. W3Schools. (2023). Java Tutorial. Diakses dari: https://www.w3schools.com/java/

#  Laporan Modul 2: Review Konsep Dasar OOP Menggunakan Java
*Mata Kuliah:* Praktikum design pattern  
*Nama:* Nadila Zulfi    
*NIM:* 2024573010007    
*Kelas:* TI 2A
### 1. Abstrak
Object-Oriented Programming (OOP) merupakan paradigma pemrograman yang menggunakan konsep objek dan kelas. Penelitian ini bertujuan untuk memahami dasar OOP dalam bahasa Java, seperti class, object, inheritance, encapsulation, dan polymorphism. Hasilnya menunjukkan bahwa OOP membantu membuat program lebih terstruktur, mudah dipahami, dan mudah dikembangkan.
### 2.  Tujuan
1. Memahami konsep dasar pemrograman berorientasi objek (OOP) dalam Java.
2. Mampu membuat dan menggunakan class, object, attribute, dan method.
3. Memahami penggunaan akses modifier (public, private, protected, default).
### 3.  Class dan Object
1. Class adalah blueprint atau cetakan untuk membuat objek. Class mendefinisikan atribut (variabel) dan method (fungsi) yang dimiliki oleh objek.
2. Object adalah instance dari class. Object memiliki state (nilai dari atribut) dan behavior (method).
### 4. Langkah Praktikum
1. Buka project pada praktikum sebelumnya menggunakan intellij IDEA
2. Buat sebuah package baru di dalam folder src dengan cara klik kanan pada folder src kemudian pilih New -> Package. Beri nama modul_2.
3. Buat Sebuah package baru lagi didalam package modul_2 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_1
4. Kemudian buat sebuah class baru dengan nama Mahasiswa dan isikan kode berikut:
```java
package praktikum_2.bagian_1;

public class Mahasiswa {
    String nama;
    int umur;
}
```
5. buat sebuah class baru dengan nama Main dan isikan kode berikut:
```java
package praktikum_2.bagian_1;

public class Main {
    public static void main(String[] args) {
        // Membuat object dari class Mahasiswa
        Mahasiswa mhs1 = new Mahasiswa();

        // Mengisi nilai atribut
        mhs1.nama = "Budi";
        mhs1.umur = 20;

        // Menampilkan nilai atribut
        System.out.println("Nama: " + mhs1.nama);
        System.out.println("Umur: " + mhs1.umur);
    }
}
```
6. Jalankan dan lihat hasilnya.
   ![output1](./gambar/output1.png)
### 7. Latihan
1. Buatlah class Buku dengan atribut judul dan pengarang.
2. Buat object dari class Buku dan isi nilai atributnya.
3. Tampilkan nilai atribut tersebut.
```java
package praktikum_2.latihan_1;

public class Buku {
    String judul;
    String pengarang;
}
```
```java
package praktikum_2.latihan_1;

public class Main {
    public static void main(String[] args) {
        // Membuat object dari class Buku
        Buku buku1 = new Buku();

        // Mengisi nilai atribut
        buku1.judul = "Belajar Java";
        buku1.pengarang = "Ahmad Rizky";

        // Menampilkan nilai atribut
        System.out.println("Judul     : " + buku1.judul);
        System.out.println("Pengarang : " + buku1.pengarang);
    }
}

```
![hasil1](./gambar/hasil1.png)

### 8. Attribute dan Method
1. Attribute adalah variabel yang dimiliki oleh class atau object.
2. Method adalah fungsi atau perilaku yang dimiliki oleh class atau object.
### 9. Langkah Praktikum
1. Buat Sebuah package baru lagi didalam package modul_2 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_2
2. Kemudian buat sebuah class baru dengan nama Kalkulator dan isikan kode berikut:
```java
package praktikum_2.bagian_2;

public class Kalkulator {
    // Atribut
    int angka1;
    int angka2;

    // Method
    int tambah() {
        return angka1 + angka2;
    }
}
```
3. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:
```java
package praktikum_2.bagian_2;

public class Main {
    public static void main(String[] args) {
        Kalkulator kalkulator = new Kalkulator();
        kalkulator.angka1 = 5;
        kalkulator.angka2 = 10;

        System.out.println("Hasil Penjumlahan: " + kalkulator.tambah());
    }
}
```
4. Jalankan program untuk melihat hasilnya.
![output2](./gambar/output2.png)
### 5. Latihan
1. Buat class Lingkaran dengan atribut jariJari.
2. Tambahkan method hitungLuas() yang mengembalikan nilai luas lingkaran.
3. Buat object dari class Lingkaran dan panggil method hitungLuas().
```java
package praktikum_2.latihan_2;

public class Lingkaran {
    // Atribut
    double jariJari;

    // Method
    double hitungLuas() {
        return Math.PI * jariJari * jariJari;
    }
}
```
```java
package praktikum_2.latihan_2;

public class Main {
public static void main(String[] args) {
// Membuat object dari class Lingkaran
Lingkaran lingkaran = new Lingkaran();

        // Mengisi nilai atribut
        lingkaran.jariJari = 7;

        // Memanggil method hitungLuas()
        System.out.println("Jari-jari : " + lingkaran.jariJari);
        System.out.println("Luas      : " + lingkaran.hitungLuas());
    }
}
```
![hasil2](./gambar/hasil2.png)
### 10. Akses Modifier
1. Akses Modifier menentukan tingkat akses dari class, atribut, atau method.
2. Jenis akses modifier:
   public : Dapat diakses dari mana saja.
   private : Hanya dapat diakses dalam class yang sama.
   protected : Dapat diakses dalam package yang sama dan subclass.
   default : Hanya dapat diakses dalam package yang sama
### 11. Langkah Praktikum
1. Buat Sebuah package baru lagi didalam package modul_2 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_3
2. Kemudian buat sebuah class baru dengan nama AksesModifier dan isikan kode berikut:
```java
package praktikum_2.bagian_3;

public class AksesModifier {
    public int publicVar = 1;
    private int privateVar = 2;
    protected int protectedVar = 3;
    int defaultVar = 4; // default

    public void tampilkan() {
        System.out.println("Public: " + publicVar);
        System.out.println("Private: " + privateVar);
        System.out.println("Protected: " + protectedVar);
        System.out.println("Default: " + defaultVar);
    }
}
```
3. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:
```java
package praktikum_2.bagian_3;

public class Main {
    public static void main(String[] args) {
        AksesModifier contoh = new AksesModifier();
        contoh.tampilkan();

        // System.out.println(contoh.privateVar); // Error: privateVar tidak dapat diakses
    }
}
```
4. Jalankan program untuk melihat hasilnya.
![output3](./gambar/output3.png)

### 12. Latihan
1. Buat class AkunBank dengan atribut saldo (private) dan method tampilkanSaldo() (public).
2. Coba akses atribut saldo langsung dari luar class. Apa yang terjadi?
```java
package praktikum_2.latihan_3;

public class AkunBank {
    // Atribut private - tidak bisa diakses langsung dari luar class
    private double saldo = 1000000;

    // Method public - bisa diakses dari mana saja
    public void tampilkanSaldo() {
        System.out.println("Saldo : Rp " + saldo);
    }
}
```
```java
package praktikum_2.latihan_3;

public class Main {
public static void main(String[] args) {
AkunBank akun = new AkunBank();

        // Mengakses method public - BERHASIL
        akun.tampilkanSaldo();

        // Mengakses atribut private langsung - ERROR
        // System.out.println(akun.saldo); // Error: saldo has private access in AkunBank
    }
}
```
![hasil3](./gambar/hasil3.png)

### 13. Setter dan Getter
1. Setter adalah method untuk mengubah nilai atribut.
2. Getter adalah method untuk mengambil nilai atribut.
3. Setter dan Getter digunakan untuk mengakses atribut yang memiliki akses modifier private.
### 13. Langkah Praktikum
1. Buat Sebuah package baru lagi didalam package modul_2 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_4
2. Kemudian buat sebuah class baru dengan nama Mobil dan isikan kode berikut:
```java
package praktikum_2.bagian_4;

public class Mobil {
    private String merk;

    // Setter
    public void setMerk(String merk) {
        this.merk = merk;
    }

    // Getter
    public String getMerk() {
        return merk;
    }
}
```
3. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:
```java
package praktikum_2.bagian_4;

public class Main {
    public static void main(String[] args) {
        Mobil mobil = new Mobil();
        mobil.setMerk("Toyota");

        System.out.println("Merk Mobil: " + mobil.getMerk());
    }
}
```
4. Jalankan program untuk melihat hasilnya.
![output4](./gambar/output4.png)

### 14.  Latihan
1. Buat class Mahasiswa dengan atribut nama (private) dan nim (private).
2. Buat setter dan getter untuk kedua atribut tersebut.
3. Buat object dari class Mahasiswa dan gunakan setter untuk mengisi nilai atribut.
```java
package praktikum_2.latihan_4;

public class Mahasiswa {
    // Atribut private
    private String nama;
    private String nim;

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }
}
```
```java
package praktikum_2.latihan_4;

public class Main {
    public static void main(String[] args) {
        // Membuat object dari class Mahasiswa
        Mahasiswa mhs = new Mahasiswa();

        // Mengisi nilai atribut menggunakan setter
        mhs.setNama("Budi");
        mhs.setNim("2024001");

        // Menampilkan nilai atribut menggunakan getter
        System.out.println("Nama : " + mhs.getNama());
        System.out.println("NIM  : " + mhs.getNim());
    }
}
```
![hasil4](./gambar/hasil4.png)

### 15. Constructor
Constructor adalah method khusus yang dipanggil saat object dibuat.
Jenis constructor:
Default Constructor : Tanpa parameter.
Parameterized Constructor : Dengan parameter.
Constructor Overloading : Beberapa constructor dengan parameter berbeda.
### 16. Langkah Praktikum
1. Buat Sebuah package baru lagi didalam package modul_2 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_5
2. Kemudian buat sebuah class baru dengan nama Person dan isikan kode berikut:
```java
package praktikum_2.bagian_5;

public class Person {
    private String nama;
    private int umur;

    // Default Constructor
    public Person() {
        nama = "Unknown";
        umur = 0;
    }

    // Parameterized Constructor
    public Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Method
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}
```
3. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:
```java
package praktikum_2.bagian_5;

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person();
        Person person2 = new Person("Budi", 25);

        person1.tampilkanInfo();
        person2.tampilkanInfo();
    }
}
```
4. Jalankan program untuk melihat hasilnya.
![output5](./gambar/output5.png)

### 17. Latihan
1. Buat class Barang dengan atribut namaBarang dan harga.
2. Buat default constructor dan parameterized constructor.
3. Buat object dari class Barang menggunakan kedua constructor tersebut.
```java
package praktikum_2.latihan_5;

public class Barang {
    private String namaBarang;
    private double harga;

    // Default Constructor
    public Barang() {
        namaBarang = "Unknown";
        harga = 0;
    }

    // Parameterized Constructor
    public Barang(String namaBarang, double harga) {
        this.namaBarang = namaBarang;
        this.harga = harga;
    }

    // Method tampilkan info
    public void tampilkanInfo() {
        System.out.println("Nama Barang : " + namaBarang);
        System.out.println("Harga       : Rp " + harga);
    }
}

```
```java
package praktikum_2.latihan_5;

public class Main {
    public static void main(String[] args) {
        // Menggunakan default constructor
        Barang barang1 = new Barang();
        System.out.println("=== Barang 1 (Default Constructor) ===");
        barang1.tampilkanInfo();

        System.out.println();

        // Menggunakan parameterized constructor
        Barang barang2 = new Barang("Laptop", 8500000);
        System.out.println("=== Barang 2 (Parameterized Constructor) ===");
        barang2.tampilkanInfo();
    }
}
```
![hasil5](./gambar/hasil5.png)
### 18. Sistem Manajemen Perpustakaan Sederhana
Berikut adalah contoh program konsol sederhana yang mengimplementasikan seluruh konsep yang telah dibahas sebelumnya, yaitu class, object, attribute, method, akses modifier, setter-getter, dan constructor. Program ini adalah sistem manajemen perpustakaan sederhana yang memungkinkan pengguna untuk menambahkan buku, menampilkan daftar buku, dan mencari buku berdasarkan judul.
### 19. Langkah Praktikum
1. Buat Sebuah package baru lagi didalam package modul_2 dengan cara klik kanan dan pilih New -> Package. Beri nama bagian_6
2. Kemudian buat sebuah class baru dengan nama Buku dan isikan kode berikut:
```java
package praktikum_2.bagian_6;

public class Buku {
    // Atribut (private)
    private String judul;
    private String pengarang;
    private int tahunTerbit;

    // Constructor (default)
    public Buku() {
        this.judul = "Unknown";
        this.pengarang = "Unknown";
        this.tahunTerbit = 0;
    }

    // Constructor (parameterized)
    public Buku(String judul, String pengarang, int tahunTerbit) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahunTerbit = tahunTerbit;
    }

    // Setter dan Getter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public void setPengarang(String pengarang) {
        this.pengarang = pengarang;
    }

    public String getPengarang() {
        return pengarang;
    }

    public void setTahunTerbit(int tahunTerbit) {
        this.tahunTerbit = tahunTerbit;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }

    // Method untuk menampilkan informasi buku
    public void tampilkanInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Pengarang: " + pengarang);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("------------------------------------");
    }
}
```
3. Kemudian buat sebuah class baru dengan nama Perpustakaan dan isikan kode berikut:
```java
package praktikum_2.bagian_6;

import java.util.ArrayList;

public class Perpustakaan {
    // Atribut (private)
    private ArrayList<Buku> daftarBuku;

    // Constructor
    public Perpustakaan() {
        daftarBuku = new ArrayList<>();
    }

    // Method untuk menambahkan buku
    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
        System.out.println("Buku berhasil ditambahkan!");
    }

    // Method untuk menampilkan semua buku
    public void tampilkanSemuaBuku() {
        if (daftarBuku.isEmpty()) {
            System.out.println("Tidak ada buku dalam perpustakaan.");
        } else {
            System.out.println("Daftar Buku:");
            for (Buku buku : daftarBuku) {
                buku.tampilkanInfo();
            }
        }
    }

    // Method untuk mencari buku berdasarkan judul
    public void cariBuku(String judul) {
        boolean ditemukan = false;
        for (Buku buku : daftarBuku) {
            if (buku.getJudul().equalsIgnoreCase(judul)) {
                System.out.println("Buku ditemukan:");
                buku.tampilkanInfo();
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Buku dengan judul \"" + judul + "\" tidak ditemukan.");
        }
    }
}
```
4. Kemudian buat sebuah class baru dengan nama Main dan isikan kode berikut:
```java
package praktikum_2.bagian_6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Perpustakaan perpustakaan = new Perpustakaan();
        int pilihan;

        do {
            // Menu
            System.out.println("\n=== Sistem Manajemen Perpustakaan ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Semua Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // Membersihkan newline

            switch (pilihan) {
                case 1:
                    // Tambah Buku
                    System.out.print("Masukkan judul buku: ");
                    String judul = scanner.nextLine();
                    System.out.print("Masukkan nama pengarang: ");
                    String pengarang = scanner.nextLine();
                    System.out.print("Masukkan tahun terbit: ");
                    int tahunTerbit = scanner.nextInt();
                    scanner.nextLine(); // Membersihkan newline

                    Buku bukuBaru = new Buku(judul, pengarang, tahunTerbit);
                    perpustakaan.tambahBuku(bukuBaru);
                    break;

                case 2:
                    // Tampilkan Semua Buku
                    perpustakaan.tampilkanSemuaBuku();
                    break;

                case 3:
                    // Cari Buku
                    System.out.print("Masukkan judul buku yang dicari: ");
                    String judulCari = scanner.nextLine();
                    perpustakaan.cariBuku(judulCari);
                    break;

                case 4:
                    // Keluar
                    System.out.println("Terima kasih telah menggunakan sistem ini!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (pilihan != 4);

        scanner.close();
    }
}
```
5. Jalankan program untuk melihat hasilnya.
![output6](./gambar/output6.png)

### 20.Analisa Dan Pembahasan
Inheritance dalam Java adalah konsep pewarisan yang memungkinkan sebuah kelas (subclass) menggunakan kembali atribut dan metode dari kelas lain (superclass) menggunakan kata kunci extends.
### 21. Kesimpulan
Inheritance mempermudah pengelolaan struktur program secara hirarkis, membuat kode lebih rapi, dan mempermudah pemeliharaan karena perubahan pada induk otomatis akan diterapkan pada kelas-kelas turunannya.
### 22.Referensi
1. W3Schools. Java Inheritance. w3schools.com/java/java_inheritance.asp
2. Modul Praktikum: Inheritance pada Java. hackmd.io/@mohdrzu/Bygtu8g0iJg