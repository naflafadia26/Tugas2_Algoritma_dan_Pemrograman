import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String golongan;
        int jamLembur;

        double gajiPokok = 0;
        double gajiLembur = 0;
        double totalPenghasilan;

        System.out.println("===== PROGRAM GAJI KARYAWAN =====");

        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        golongan = input.nextLine();

        System.out.print("Masukkan Jam Lembur: ");
        jamLembur = input.nextInt();

        if (golongan.equalsIgnoreCase("A")) {

            gajiPokok = 5000000;

        } else if (golongan.equalsIgnoreCase("B")) {

            gajiPokok = 6500000;

        } else if (golongan.equalsIgnoreCase("C")) {

            gajiPokok = 9500000;

        } else {

            System.out.println("Golongan tidak valid!");
            return;
        }

        if (jamLembur == 1) {

            gajiLembur = 0.30 * gajiPokok;

        } else if (jamLembur == 2) {

            gajiLembur = 0.32 * gajiPokok;

        } else if (jamLembur == 3) {

            gajiLembur = 0.34 * gajiPokok;

        } else if (jamLembur == 4) {

            gajiLembur = 0.36 * gajiPokok;

        } else if (jamLembur >= 5) {

            gajiLembur = 0.38 * gajiPokok;

        } else {

            gajiLembur = 0;
        }

        totalPenghasilan = gajiPokok + gajiLembur;

        System.out.println("\n===== HASIL PERHITUNGAN =====");
        System.out.println("Golongan Karyawan : " + golongan.toUpperCase());
        System.out.println("Gaji Pokok        : Rp " + gajiPokok);
        System.out.println("Jam Lembur        : " + jamLembur + " Jam");
        System.out.println("Gaji Lembur       : Rp " + gajiLembur);
        System.out.println("--------------------------------");
        System.out.println("Total Penghasilan : Rp " + totalPenghasilan);
    }
}
