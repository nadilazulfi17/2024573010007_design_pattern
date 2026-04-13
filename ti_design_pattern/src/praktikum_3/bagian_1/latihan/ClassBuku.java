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
