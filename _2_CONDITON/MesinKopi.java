public class MesinKopi {
    public static void main(String[] args) {
        System.out.println("--- Mesin Menyala ---");

        if (args.length > 0) {
            String pilihan = args[0]; 
            buatKopi(pilihan);
        } else {
            tampilkanMenu();
        }
    }

    public static void tampilkanMenu() {
        System.out.println("Menu: Espresso, Latte, Cappuccino");
    }

    public static void buatKopi(String jenis) {
        System.out.println("Sedang menyeduh... " + jenis + " Anda sudah jadi!");
    }
}