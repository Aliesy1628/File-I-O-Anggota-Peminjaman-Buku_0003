import java.util.ArrayList;
import java.util.List;

import Anggota.Anggota;
import Anggota.Dosen;
import Anggota.Mahasiswa;
import Anggota.Karyawan;

public class Main {
    public static void main(String[] args) {
    
        List<Anggota> daftarAnggota = new ArrayList<>();
        daftarAnggota.add(new Mahasiswa("Ahzar", "0003", "M")); //Menambahkan daftar anggota
        daftarAnggota.add(new Dosen("Bu Puji", "0001", "d")); //Menambahkan daftar anggota
        daftarAnggota.add(new Karyawan("Aika", "0002", "k")); //Menambahkan daftar anggota

        AnggotaFileIO.simpanAnggota(daftarAnggota, "data_anggota.txt"); //Menyimpan data ke txt

        List<Anggota> bacaAnggota = AnggotaFileIO.bacaAnggota("data_anggota.txt"); // Digunakan untuk membaca data dari txt nya
        for (Anggota a : bacaAnggota) {
            System.out.println("Nama: " + a.getNama() + ", ID: " + a.getId() + ", Jenis: " + a.getKodeJenis());
        }
    }
}
