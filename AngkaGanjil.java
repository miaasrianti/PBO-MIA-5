import java.util.Scanner;
public class AngkaGanjil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan banyak angka: ");
        int n = sc.nextInt();
        int total = 0;
        System.out.print("Deret angka ganjil: ");
        int current = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(current + " ");
            total += current;
            current += 2;
        }
        System.out.println();
        System.out.println("Total penjumlahan : " + total);
    }
}

