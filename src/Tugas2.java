import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Masukkan Golongan : A/B/C");

        String Inputan = scanner.nextLine().toUpperCase();

        System.out.println("Masukkan Jam Lembur :");

        int jam_lembur = scanner.nextInt();

        int Gaji_pokok = 0;
        double Persenan_lembur = 0;

        if (Inputan.equals("A")){
            Gaji_pokok = 5_000_000;
        } else if (Inputan.equals("B")) {
            Gaji_pokok = 6_500_000;
        } else if (Inputan.equals("C")) {
            Gaji_pokok = 9_500_000;
        }else {
            System.out.println("Golongan Anda tidak tersedia");
            return;
        }

        if (jam_lembur == 1) {
            Persenan_lembur = 30;
        } else if (jam_lembur == 2 ) {
            Persenan_lembur =32;
        } else if (jam_lembur == 3) {
            Persenan_lembur = 34;
        } else if (jam_lembur == 4) {
            Persenan_lembur = 36;
        } else if (jam_lembur >= 5) {
            Persenan_lembur = 38;
        }else {
            Persenan_lembur = 0;
        }

        double Gaji_lembur = Gaji_pokok * Persenan_lembur/100;
        double Total_Gaji = Gaji_pokok + Gaji_lembur;

        System.out.println(Total_Gaji);
    }
}