import java.util.*;

/**
 * Kelas utama untuk aplikasi kalkulator.
 * Kelas ini berisi entry point (metode main) yang mengelola
 * input pengguna dan menampilkan hasil perhitungan.
 */
public class Calculator {
    /**
     * Menyimpan hasil perhitungan sebelumnya untuk digunakan
     * dalam operasi berantai (misalnya, "+ 5").
     */
    private static double prevResult = 0;

    /**
     * Metode main (entry point) dari program.
     * Metode ini akan terus meminta pengguna memasukkan ekspresi matematika
     * sampai pengguna mengetik 'q' untuk keluar.
     * <p>
     * Mendukung penggunaan hasil sebelumnya jika input dimulai dengan operator.
     *
     * @param args Argumen baris perintah (tidak digunakan dalam aplikasi ini).
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Enter expression (or 'q' to exit): ");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("q")) {
                System.out.println("You have exited the calculator.\nBye.");
                break;
            }
            // Menggunakan hasil sebelumnya jika input diawali operator
            if (input.charAt(0) == '+' || input.charAt(0) == '-' || input.charAt(0) == '*' || input.charAt(0) == '/') {
                input = prevResult + input;
            }
            prevResult = helper.evaluate(input);
            System.out.println("Result: " + prevResult);
        }
        sc.close();
    }
}