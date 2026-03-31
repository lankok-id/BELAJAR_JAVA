package myPackage;

public class Handphone {
    // 1. Atribut (Private: Agar tidak bisa diakses langsung dari luar)
    private String merk;
    private int baterai;

    // 2. Constructor (Public: Untuk membuat objek baru)
    public Handphone(String merkAwal) {
        this.merk = merkAwal;
        this.baterai = 100; // Default baterai penuh
    }

    // 3. Setter (Public: Untuk mengubah nilai atribut private)
    public void setMerk(String merkBaru) {
        this.merk = merkBaru;
    }

    // 4. Getter (Public: Untuk mengambil nilai atribut private)
    public String getMerk() {
        return this.merk;
    }

    // 5. Method Void (Melakukan aksi tanpa mengembalikan nilai)
    public void gunakanAplikasi(String namaApp) {
        if (baterai > 10) {
            System.out.println("Membuka " + namaApp + "...");
            baterai -= 10;
        } else {
            System.out.println("Baterai lemah! Cas dulu.");
        }
    }

    // 6. Method Return (Mengembalikan nilai/data tertentu)
    public String cekStatusBaterai() {
        return "Sisa baterai saat ini: " + baterai + "%";
    }
}