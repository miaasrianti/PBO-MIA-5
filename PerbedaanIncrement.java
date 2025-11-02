public class PerbedaanIncrement {
    public static void main(String[] args) {
        System.out.println("Contoh dengan i++ (post-increment):");
        int i = 0;
        while (i < 3) {
            System.out.println("nilai yg dicetak = " + i++); // cetak dulu i, baru i++
        }

        System.out.println("\nContoh dengan ++i (pre-increment):");
        i = 0;
        while (i < 3) {
            System.out.println("nilai yg dicetak = " + ++i); // ++i dulu, baru cetak
        }
    }
}

