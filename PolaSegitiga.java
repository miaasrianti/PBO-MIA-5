public class PolaSegitiga {
    public static void main(String[] args) {
        // ---- Half Triangle ----
        System.out.println("Half Triangle");
        int baris = 5;
        for (int i = 1; i <= baris; i++) {
            // cetak spasi agar segitiga miring ke kanan
            for (int s = baris; s > i; s--) {
                System.out.print(" ");
            }
            // cetak bintang ganjil 1,3,5,7,9
            for (int j = 1; j <= (i * 2 - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // ---- Full Triangle ----
        System.out.println("\nFull Triangle");
        // bagian naik
        for (int i = 1; i <= 3; i++) {
            for (int s = 3; s > i; s--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (i * 2 - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // bagian turun
        for (int i = 2; i >= 1; i--) {
            for (int s = 3; s > i; s--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (i * 2 - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}



