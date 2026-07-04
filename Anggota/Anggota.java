package Anggota;

public class Anggota {

    private String nama;
    private String id;
    private String kodeJenis;

    public Anggota(String nama, String id, String kodeJenis) {
        this.nama = nama;
        this.id = id;
        this.kodeJenis = kodeJenis;
    }

    public String getNama() {
        return nama;
    }

    public String getId() {
        return id;
    }

    public String getKodeJenis() {
        return kodeJenis;
    }
}
