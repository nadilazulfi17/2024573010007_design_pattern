package praktikum_3.bagian_3.latihan;

class Laptop {

    private Processor processor; // composition
    private RAM ram;             // composition

    public Laptop() {
        processor = new Processor();
        ram = new RAM();
    }

    void nyalakan() {
        System.out.println("Laptop dinyalakan...");
        processor.jalankan();
        ram.baca();
        ram.tulis();
    }
}
