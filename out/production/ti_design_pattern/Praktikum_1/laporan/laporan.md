# Laporan Modul 1: PRAKTIKUM DESIGN PATTERN
*Mata Kuliah:* Praktikum design pattern  
*Nama:* Nadila Zulfi    
*NIM:* 2024573010007
*Kelas:* TI 2A
## 1. Abstrak
Praktikum ini bertujuan untuk memahami konsep modularitas dalam pemrograman VHDL dengan menggunakan procedure, function, dan impure function. Pada praktikum ini dilakukan proses refactoring kode dari sebuah simulasi statistik keracunan makanan agar menjadi lebih terstruktur dan modular. Dengan memecah program menjadi beberapa bagian fungsi dan prosedur, kode menjadi lebih mudah dipahami, dirawat, serta dikembangkan. Selain itu, penggunaan modularitas juga membantu meningkatkan efisiensi dalam pengolahan data serta mengurangi kompleksitas program. Hasil dari praktikum menunjukkan bahwa implementasi procedure, function, dan impure function dapat menghasilkan output yang sama dengan program awal, namun dengan struktur kode yang lebih rapi dan sistematis. Dengan demikian, praktikum ini memberikan pemahaman mengenai pentingnya penerapan konsep modular dalam pengembangan program untuk meningkatkan kualitas dan keterbacaan kode.
## 2. Review Dasar Pemrograman Java
### Tujuan
Memahami sintaks dasar pemrograman Java.
Mampu membuat program sederhana menggunakan Java.
Memahami konsep variabel, tipe data, operator, percabangan, dan perulangan.
Mampu menyelesaikan masalah sederhana dengan menerapkan konsep dasar pemrograman Java.
## 3.  Pengenalan Java dan Lingkungan Pengembangan
Java adalah bahasa pemrograman berorientasi objek yang populer dan banyak digunakan untuk pengembangan aplikasi desktop, web, dan mobile. Java menggunakan sintaks yang mirip dengan C++ tetapi dirancang untuk lebih mudah dipahami dan digunakan.

Untuk memulai pemrograman Java, Anda perlu:

JDK (Java Development Kit): Berisi compiler dan tools untuk mengembangkan program Java.
IDE (Integrated Development Environment): Seperti IntelliJ IDEA, Eclipse, atau NetBeans untuk menulis dan menjalankan kode.
## 4.Langkah Praktikum
1. Buat Sebuah class didalam package modul_1 dengan cara klik kanan dan pilih New -> Java Class. Beri nama HelloWorld
2.  Isikan kode dibawah ini.
```java
package Praktikum_1;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```
output
![outputhelloword](./gambar/outputhelloword.png)
### 5. Variabel dan Tipe Data
#### Langkah Praktikum
1. Buat sebuah class baru di dalam package modul_1 dan beri nama Variable
2. Tuliskan kode berikut:
```java
package Praktikum_1;

public class Variabel {
    public static void main(String[] args) {
        int umur = 20;
        double tinggi = 1.75;
        boolean isMahasiswa = true;
        char jenisKelamin = 'L';
        String nama = "Budi";

        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Tinggi: " + tinggi);
        System.out.println("Mahasiswa: " + isMahasiswa);
        System.out.println("Jenis Kelamin: " + jenisKelamin);
    }
}
```
### 6. Jalankan program nya untuk melihat hasil.
![outputvarubel](./gambar/output%20varibel.png)
### Latihan
buatlah program untuk menampilkan data diri anda yg lengkap dengan atribut berikut:Nama Lengkap,Tempat Lahir,Tanggal Lahir,Golongan Darah,Umur,Tinggi Badan,Jenis Kelamin,Agama,Pekerjaaan
```java
package Praktikum_1.latihan;

public class DataDiri {
    public static void main(String[] args) {
        String namalengkap = "Nadila Zulfi";
        String tempatlahir ="Aceh Utara ";
        String tanggallahir ="7/7/2006";
        char golonganDarah = 'A';

        int umur = 19;
        double tinggibadan = 148;
        char jenisKelamin = 'P';
        String Agama ="islam";
        String Pekerjaan ="mahasiswa";



        System.out.println("Nama: " + namalengkap);
        System.out.println("Tempat: " + tempatlahir);
        System.out.println("Tanggal: " + tanggallahir);
        System.out.println("Golongan Darah: " + golonganDarah);
        System.out.println("Umur: " + umur);
        System.out.println("Tinggi: " + tinggibadan);
        System.out.println("Agama: " + Agama);
        System.out.println("Pekerjaan: " + Pekerjaan);
    }
}
```
![outputdatadiri](./gambar/outputdatadiri.png)
### 7 . Operator dan Ekspresi
#### Langkah Praktikum
1. Buat sebuah class baru di dalam package modul_1 dengan nama Operator.
2. Tuliskan kode yang diberikan pada modul dan jalankan program untuk melihat hasilnya.
```java
package Praktikum_1;

public class Operator {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        System.out.println("a + b = " + (a + b));
        System.out.println("a > b? " + (a > b));
        System.out.println("a == b? " + (a == b));
    }
}
```
### 8. Jalankan program nya untuk melihat hasil.
![outputoperator](./gambar/outputoperator.png)
###  Latihan
Buat program untuk menghitung luas persegi panjang(panjang*lebar)
```java
package Praktikum_1.latihan;

public class PanjangLebar {
    public static void main(String[] args){
        int panjang = 10;
        int lebar = 5;

        int luas = panjang + lebar;

        System.out.println("panjang = " + panjang);
        System.out.println("lebar = " + lebar);
        System.out.println("luas persegi panjang = " + luas);
    }

}
```
![outputpanjanglebar](./gambar/outputpanjanglebar.png)
### 9.  Percabangan (If-Else dan Switch-Case)
#### Langkah Praktikum
1. Buat sebuah class baru di dalam package modul_1 dengan nama Percabangan.
2. Tuliskan kode pada modul lalu jalankan programnya.
```java
package Praktikum_1;

public class Percabangan {
    public static void main(String[] args) {
        int nilai = 85;

        if (nilai >= 75) {
            System.out.println("Anda lulus!");
        } else {
            System.out.println("Anda tidak lulus.");
        }
    }
}
```
### 10. Jalankan program nya untuk melihat hasil.
![outputpercabangan](./gambar/outputpercabangan.png)
###  Latihan
Buat program untuk menentukan bilangan genap atau ganjil.
```java
package Praktikum_1.latihan;

public class GenapGanjil {
    public static void main(String[] args) {
        int angka = 7;

        if (angka % 2 == 0) {
            System.out.println("Angka " + angka + " adalah bilangan genap.");
        } else {
            System.out.println("Angka " + angka + " adalah bilangan ganjil.");
        }
    }
}
```
![outputgenapganjil](./gambar/outputgenapganjil.png)
### 11. Perulangan (For, While, Do-While)
#### Langkah Praktikum
1. Buat sebuah class baru di dalam package modul_1 dengan nama Perulangan.
2. Tuliskan kode pada modul lalu jalankan programnya.
```java
package Praktikum_1;

public class Perulangan {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iterasi ke-" + i);
        }
    }
}

```
### 12. Jalankan program nya untuk melihat hasil.
![outputperulangan](./gambar/outputperulangan.png)
###  Latihan
Buat program untuk mencetak bilangan ganjil dari 1 sampai 20 menggunakan:for,while,do-while
1. for
```java
package Praktikum_1.latihan;

public class GanjilFor {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
    }
}
```
2. while
```java
package Praktikum_1.latihan;

public class WhileGanjil {
    public static void main(String[] args) {
        int i = 1;

        while (i <= 20) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
            i++;
        }
    }
}
```
3. do-while
```java
package Praktikum_1.latihan;

public class DoWhileGanjil {
    public static void main(String[] args) {
        int i = 1;

        do {
            if (i % 2 != 0) {
                System.out.println(i);
            }
            i++;
        } while (i <= 20);
    }
}
```
### 13. Practice Problem dan Solusi
Practice Problem
1. Buat program untuk:
2. Menghitung faktorial dari suatu bilangan
3. Mengecek apakah suatu bilangan prima
4. Mencetak pola segitiga menggunakan tanda *

   Solusi 
1. Buat sebuah class baru di dalam package modul_1 dengan nama Factorial. Setelah itu, isi class tersebut dengan kode yang telah disediakan, lalu jalankan programnya untuk melihat hasil yang ditampilkan.
```java
package Praktikum_1;

public class Factorial {
    public static void main(String[] args) {
        int n = 5;
        int hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        System.out.println("Faktorial dari " + n + " adalah " + hasil);
    }
}

```
![outputfactorial](./gambar/outputfactorial.png)
2. Buat sebuah class baru di dalam package modul_1 dengan nama Prima. Setelah itu, isi class tersebut dengan kode yang telah disediakan, kemudian jalankan programnya untuk melihat hasilnya.
```java
package Praktikum_1;

public class Prima {
    public static void main(String[] args) {
        int n = 7;
        boolean isPrima = true;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                isPrima = false;
                break;
            }
        }

        System.out.println(n + (isPrima ? " adalah bilangan prima." : " bukan bilangan prima."));
    }
}
```
![outputprima](./gambar/outputprima.png)
3. Buat sebuah class baru di dalam package modul_1 dengan nama Segitiga. Setelah itu, isi class tersebut dengan kode yang telah disediakan, lalu jalankan programnya untuk melihat hasil yang ditampilkan.
```java
package Praktikum_1;

public class Segitiga {
    public static void main(String[] args) {
        int tinggi = 5;

        for (int i = 1; i <= tinggi; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```
![outpusegitiga](./gambar/outputsegitiga.png)
### Analisa dan Pembahasan
Modul Review Dasar Pemrograman Java menjelaskan tentang dasar-dasar pemrograman menggunakan bahasa Java. Pada modul ini dijelaskan beberapa materi penting seperti pengenalan Java, variabel dan tipe data, operator, percabangan, dan perulangan.

Java merupakan bahasa pemrograman yang banyak digunakan untuk membuat berbagai aplikasi. Untuk menjalankan program Java diperlukan JDK sebagai compiler dan IDE seperti IntelliJ IDEA untuk menulis serta menjalankan kode program.

Selain itu, modul ini juga menjelaskan penggunaan variabel dan tipe data untuk menyimpan data, serta operator yang digunakan untuk melakukan perhitungan atau perbandingan nilai. Kemudian dijelaskan juga percabangan yang digunakan untuk mengambil keputusan dan perulangan yang digunakan untuk menjalankan perintah secara berulang.

Pada bagian latihan, mahasiswa diminta membuat beberapa program sederhana seperti menghitung faktorial, mengecek bilangan prima, dan membuat pola segitiga. Latihan ini bertujuan agar mahasiswa dapat memahami dan menerapkan konsep dasar pemrograman Java dengan baik.
### Kesimpulan
Berdasarkan praktikum yang telah dilakukan, dapat disimpulkan bahwa modul ini membantu memahami dasar-dasar pemrograman Java seperti variabel, tipe data, operator, percabangan, dan perulangan. Dengan mempelajari materi tersebut serta mengerjakan latihan yang diberikan, pengguna dapat membuat program Java sederhana dan memahami cara kerja dasar dalam pemrograman.
### Referensi
1. Oracle. (2023). Java Programming Language Documentation. https://docs.oracle.com     
2. https://hackmd.io/@mohdrzu/BJlT87vJZe
