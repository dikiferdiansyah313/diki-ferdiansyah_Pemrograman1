package tugas;

public class pertemuan4 {

    public static void main(String[] args) {
        // Data Mahasiswa
        String nama = "Diki Ferdiansyah";
        String nim = "241011400211";

        // Input Nilai (contoh angka yang saya terapkan ke pertemuan 4 kemarin)
        double nilaiKehadiran = 90; 
        double nilaiTugas = 85;
        double nilaiUTS = 80;
        double nilaiUAS = 90;

        // Proses Hitung Nilai Akhir sesuai Bobot
        // Kehadiran 10% (0.1), Tugas 20% (0.2), UTS 30% (0.3), UAS 40% (0.4)
        double nilaiAkhir = (nilaiKehadiran * 0.1) + 
                            (nilaiTugas * 0.2) + 
                            (nilaiUTS * 0.3) + 
                            (nilaiUAS * 0.4);

        // Menampilkan Hasil
        System.out.println("=== KARTU HASIL STUDI ===");
        System.out.println("Nama        : " + nama);
        System.out.println("NIM         : " + nim);
        System.out.println("-------------------------");
        System.out.println("Nilai Akhir : " + nilaiAkhir);
        
        // Bonus: Logika Kelulusan sederhana
        if (nilaiAkhir >= 60) {
            System.out.println("Status      : LULUS");
        } else {
            System.out.println("Status      : TIDAK LULUS");
        }
        System.out.println("-------------------------");
    }
}

