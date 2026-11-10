package unguided;

public class Model implements Comparable<Model> {
    // Static Variable
    private static int jumlahEksperimen = 0;

    // Attributes
    private String namaModel;
    private double akurasi;
    private int waktuTraining;

    // Constructor
    public Model(String namaModel, double akurasi, int waktuTraining) {
        this.namaModel = namaModel;
        this.akurasi = akurasi;
        this.waktuTraining = waktuTraining;
        jumlahEksperimen++;
    }

    // Static Method
    public static int getJumlahEksperimen() {
        return jumlahEksperimen;
    }

    // Comparable: Pengurutan default berdasarkan akurasi tertinggi ke terendah (Descending)
    @Override
    public int compareTo(Model other) {
        return Double.compare(other.akurasi, this.akurasi);
    }

    // Behavior: Format representasi teks objek
    @Override
    public String toString() {
        return "Model=" + this.namaModel + ", akurasi=" + this.akurasi + ", waktu=" + this.waktuTraining + " detik";
    }

    // Getter
    public String getNamaModel() {
        return this.namaModel;
    }

    public String getNama() {
        return this.namaModel;
    }

    public double getAkurasi() {
        return this.akurasi;
    }

    public int getWaktuTraining() {
        return this.waktuTraining;
    }

    public int getWaktu() {
        return this.waktuTraining;
    }

    // Setter
    public void setNamaModel(String namaModel) {
        this.namaModel = namaModel;
    }

    public void setAkurasi(double akurasi) {
        this.akurasi = akurasi;
    }

    public void setWaktuTraining(int waktuTraining) {
        this.waktuTraining = waktuTraining;
    }
}
