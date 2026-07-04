package Anggota;

public class Karyawan extends Anggota { //Inheritance dari Anggota

    public Karyawan(String nama, String id, String kodeJenis) {
        super(nama, id, kodeJenis); // Untuk memanggil constructor kelas Anggota
    }
    
}
