import java.util.Scanner;
public class BilanganTerbesarTerkecil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Masukkan 10 bilangan:");
        int terbesar = Integer.MIN_VALUE;
        int terkecil = Integer.MAX_VALUE;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Bilangan ke-" + i + ": ");
            int x = sc.nextInt();
            if (x > terbesar) terbesar = x;
            if (x < terkecil) terkecil = x;
        }
        System.out.println("Bilangan terbesar: " + terbesar);
        System.out.println("Bilangan terkecil: " + terkecil);
    }
}

