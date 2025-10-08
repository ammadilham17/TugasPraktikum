package Tugas4;
import java.util.Scanner;
public class tugas4 {
    public static void main(String[] args) {
      String PIN_BENAR = "212009";
        int percobaan = 0;
        Scanner input = new Scanner(System.in);

        while (percobaan < 3) {
            System.out.print("Masukkan PIN (6 digit): ");
            String pin = input.nextLine();

            if (!pin.matches("\\d{6}")) {
                System.out.println("PIN harus berupa 6 digit angka. Coba lagi!\n");
                continue;
            }

            if (pin.equals(PIN_BENAR)) {
                System.out.println("Selamat datang! Transaksi dapat dilanjutkan.");
                input.close();
                return; 
            } else {
                percobaan++;
                if (percobaan < 3) {
                    System.out.println("PIN salah. Sisa percobaan: " + (3 - percobaan) + "\n");
                } else {
                    System.out.println("Kartu diblokir. Silakan hubungi bank.");
                }
            }
        }
    }
}

