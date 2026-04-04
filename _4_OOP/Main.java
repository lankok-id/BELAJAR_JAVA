// import myPackage.Handphone; kalau Handphone berada di package yang berbeda
// kalau di level yang sama ga perlu import

public class Main {
    public static void main(String[] args) {
        // Membuat objek Handphone
        Handphone hp1 = new Handphone("Samsung");
        Handphone hp2 = new Handphone("Apple");

        // Menggunakan method getter untuk mendapatkan merk handphone
        System.out.println("Merk HP 1: " + hp1.getMerk());
        System.out.println("Merk HP 2: " + hp2.getMerk());

        // Menggunakan method setter untuk mengubah merk handphone
        hp1.setMerk("Xiaomi");
        System.out.println("Merk HP 1 setelah diubah: " + hp1.getMerk());

        // Menggunakan method void untuk menggunakan aplikasi
        hp1.gunakanAplikasi("WhatsApp");
        System.out.println(hp1.cekStatusBaterai());

        hp1.gunakanAplikasi("Instagram");
        System.out.println(hp1.cekStatusBaterai());
    }
}
