package praktikum_3.bagian_4.latihan;

public class Lingkaran extends BangunDatar {

    double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    double hitungLuas() {
        return Math.PI * jariJari * jariJari;
    }
}
