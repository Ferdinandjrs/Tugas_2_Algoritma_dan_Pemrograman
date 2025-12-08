import java.util.Scanner;

public class Tugas3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[]gaji = {5_000_000,6_500_000,9_500_000};
        int[]persen_lembur = {30,32,34,36,38};

        System.out.println("Masukkan tipe golongan : A/B/C");
        String golongan = scanner.nextLine().toUpperCase();

        System.out.println("Masukkan jam lembur :");
        int jam_lembur = scanner.nextInt();

        int gaji_pokok = 0;
        int indeks_golongan = 0;

        if(golongan.equals("A")){
            indeks_golongan = 0;
        } else if (golongan.equals("B")) {
            indeks_golongan = 1;
        } else if (golongan.equals("C")) {
            indeks_golongan = 2;
        } else {
            System.out.println("Golongan anda tidak ada");
            return;
        }

        gaji_pokok = gaji[indeks_golongan];

        int persen = 0;

        if (jam_lembur == 1){
            persen = persen_lembur[0];
        } else if (jam_lembur == 2) {
            persen = persen_lembur [1];
        } else if (jam_lembur == 3) {
            persen = persen_lembur[2];
        } else if (jam_lembur == 4) {
            persen = persen_lembur[3];
        } else if (jam_lembur >= 5) {
            persen = persen_lembur[4];
        }

        double gaji_lembur = (double)gaji_pokok *persen/100;
        System.out.println(gaji_pokok+gaji_lembur);
    }
}
