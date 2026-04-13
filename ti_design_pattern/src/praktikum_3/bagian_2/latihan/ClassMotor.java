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