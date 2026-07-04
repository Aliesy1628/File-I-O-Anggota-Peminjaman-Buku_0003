package Anggota;

public class Mahasiswa extends Anggota { //Inheritance dari Anggota

    public Mahasiswa(String nama, String id, String kodeJenis) {
        super(nama, id, kodeJenis); // Untuk memanggil constructor kelas Anggota
    }

}
