import java.util.Scanner;

public class PenjumlahanRataRata {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah bilangan: ");
        int n = sc.nextInt();
        int total = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Bilangan ke-" + i + ": ");
            int x = sc.nextInt();
            total += x;
        }

        double rata = (n > 0) ? (double) total / n : 0;
        System.out.println("Total jumlah bilangan = " + total);
        System.out.println("Rata-rata = " + rata);
    }
}
