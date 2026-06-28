import java.io.*;
import java.util.Scanner;

//========================================
// CLASS LAGU
//========================================
class Lagu {
    private String judul;
    private String artis;
    private double durasi;

    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    public String getJudul() {
        return judul;
    }

    public String getArtis() {
        return artis;
    }

    public double getDurasi() {
        return durasi;
    }

    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.println("Durasi : " + durasi + " menit");
        System.out.println("--------------------------------");
    }
}

//========================================
// CLASS PLAYLIST ARRAY
//========================================
class PlaylistArray {

    private Lagu[] playlist;
    private int jumlahLagu;

    private final String FILE_NAME = "playlist.txt";

    public PlaylistArray() {
        playlist = new Lagu[10];
        jumlahLagu = 0;

        bacaFile();
    }

    //========================================
    // METHOD BACA FILE
    //========================================
    private void bacaFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader br = new BufferedReader(new FileReader(file));

            String baris;

            while ((baris = br.readLine()) != null && jumlahLagu < playlist.length) {

                String[] data = baris.split(";");

                String judul = data[0];
                String artis = data[1];
                double durasi = Double.parseDouble(data[2]);

                playlist[jumlahLagu] = new Lagu(judul, artis, durasi);
                jumlahLagu++;

            }

            br.close();

        } catch (IOException e) {

            System.out.println("Gagal membaca file.");

        }

    }

    //========================================
    // METHOD SIMPAN FILE
    //========================================
    private void simpanFile() {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));

            for (int i = 0; i < jumlahLagu; i++) {

                bw.write(
                        playlist[i].getJudul() + ";" +
                        playlist[i].getArtis() + ";" +
                        playlist[i].getDurasi());

                bw.newLine();

            }

            bw.close();

        } catch (IOException e) {

            System.out.println("Gagal menyimpan file.");

        }

    }

    //==============================
    // TRAVERSAL
    //==============================
    public void tampilkanSemuaLagu() {

        if (jumlahLagu == 0) {
            System.out.println("\nPlaylist masih kosong.");
            return;
        }

        System.out.println("\n===== DAFTAR LAGU =====");

        for (int i = 0; i < jumlahLagu; i++) {

            System.out.println("Lagu ke-" + (i + 1));
            playlist[i].tampilkanInfo();

        }

    }

    //==============================
    // INSERTION
    //==============================
    public void tambahLagu(String judul, String artis, double durasi) {

        if (jumlahLagu == playlist.length) {
            System.out.println("\nPlaylist penuh!");
            return;
        }

        playlist[jumlahLagu] = new Lagu(judul, artis, durasi);
        jumlahLagu++;

        simpanFile();

        System.out.println("\nLagu berhasil ditambahkan.");
    }

    //==============================
    // DELETION
    //==============================
    public void hapusLagu(String judul) {

        int index = -1;

        for (int i = 0; i < jumlahLagu; i++) {

            if (playlist[i].getJudul().equalsIgnoreCase(judul)) {
                index = i;
                break;
            }

        }

        if (index == -1) {
            System.out.println("\nLagu tidak ditemukan.");
            return;
        }

        // Geser elemen
        for (int i = index; i < jumlahLagu - 1; i++) {
            playlist[i] = playlist[i + 1];
        }

        playlist[jumlahLagu - 1] = null;
        jumlahLagu--;

        simpanFile();

        System.out.println("\nLagu berhasil dihapus.");
    }

    //==============================
    // LINEAR SEARCH
    //==============================
    public void cariLagu(String judul) {

        boolean ditemukan = false;

        for (int i = 0; i < jumlahLagu; i++) {

            if (playlist[i].getJudul().equalsIgnoreCase(judul)) {

                System.out.println("\nLagu ditemukan!");
                playlist[i].tampilkanInfo();

                ditemukan = true;
                break;
            }

        }

        if (!ditemukan) {
            System.out.println("\nLagu tidak ditemukan.");
        }

    }

    //==============================
    // SORTING
    //==============================
    public void urutkanLaguBerdasarkanDurasi() {

        if (jumlahLagu == 0) {
            System.out.println("\nPlaylist kosong.");
            return;
        }

        for (int i = 0; i < jumlahLagu - 1; i++) {

            for (int j = 0; j < jumlahLagu - i - 1; j++) {

                if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {

                    Lagu temp = playlist[j];
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = temp;

                }

            }

        }
        simpanFile();

        System.out.println("\nPlaylist berhasil diurutkan berdasarkan durasi.");
    }

}




//========================================
// CLASS MAIN
//========================================
public class PlaylistMusik {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        PlaylistArray playlist = new PlaylistArray();

        int pilihan;

        do {

            System.out.println("\n=================================");
            System.out.println("      MENU PLAYLIST MUSIK");
            System.out.println("=================================");
            System.out.println("1. Tampilkan semua lagu");
            System.out.println("2. Tambah lagu baru");
            System.out.println("3. Hapus lagu berdasarkan judul");
            System.out.println("4. Cari lagu berdasarkan judul");
            System.out.println("5. Urutkan lagu berdasarkan durasi");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu : ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:

                    playlist.tampilkanSemuaLagu();

                    break;

                case 2:

                    System.out.print("Judul Lagu : ");
                    String judul = input.nextLine();

                    System.out.print("Nama Artis : ");
                    String artis = input.nextLine();

                    System.out.print("Durasi Lagu : ");
                    String durasiInput = input.nextLine();
                    double durasi = Double.parseDouble(durasiInput.replace(",", "."));

                    playlist.tambahLagu(judul, artis, durasi);

                    break;

                case 3:

                    System.out.print("Masukkan judul lagu yang akan dihapus : ");
                    String hapus = input.nextLine();

                    playlist.hapusLagu(hapus);

                    break;

                case 4:

                    System.out.print("Masukkan judul lagu yang dicari : ");
                    String cari = input.nextLine();

                    playlist.cariLagu(cari);

                    break;

                case 5:

                    playlist.urutkanLaguBerdasarkanDurasi();

                    break;

                case 6:

                    System.out.println("\nTerima kasih telah menggunakan program.");

                    break;

                default:

                    System.out.println("\nMenu tidak tersedia.");

            }

        } while (pilihan != 6);

        input.close();

    }

}