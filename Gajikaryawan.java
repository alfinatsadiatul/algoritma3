package gajikaryawan;

import java.util.Scanner;

public class Gajikaryawan {
    public static void main(String[] args) {
        // Array untuk menyimpan gaji karyawan dan persen lembur
        int[] gajiPokokArray = {5000000, 6500000, 9500000};
        int[] persenLembur = {30, 32, 34, 36, 38};
        
        Scanner input = new Scanner(System.in);
        // input golongan dan jam lembur
        System.out.println("Masukkan golongan A/B/C: ");
        String golongan = input.nextLine().toUpperCase();
        
        System.out.println("Masukkan jam lembur:");
        int jamLembur = input.nextInt();
        
        int gajiPokok = 0;
        double gajiLembur = 0;
        //Menentukan gaji pokok
        if (golongan.equals("A")) {
            gajiPokok = gajiPokokArray[0];
        } else if (golongan.equals("B")) {
            gajiPokok = gajiPokokArray[1];
        } else if (golongan.equals("C")) {
            gajiPokok = gajiPokokArray[2];
        } else {
            System.out.println("Golongan tidak valid");
            input.close();
            return;
        }
        // menentukan persen lembur
        if (jamLembur == 1) {
            gajiLembur = gajiPokok * persenLembur[0]/100.0;
        } else if (jamLembur == 2) {
            gajiLembur = gajiPokok * persenLembur[1]/100.0;
        } else if (jamLembur == 3) {
            gajiLembur = gajiPokok * persenLembur[2]/100.0;
        } else if (jamLembur == 4) {
            gajiLembur = gajiPokok * persenLembur[3]/100.0;
        } else if (jamLembur >= 5) {
            gajiLembur = gajiPokok * persenLembur[4]/100.0;
        } else {
            System.out.println("Jam Lembur tidak valid");
            input.close();
            return;
        }
        // menghitung total gaji
        double totalGaji = gajiPokok + gajiLembur;
        
        //output atau tampilan hasil akhir
        System.out.println("\n ===== Hasil Gaji Karyawan =====");
        System.out.println("Golongan Karyawan: " + golongan);
        System.out.println("Gaji Pokok: " + gajiPokok);
        System.out.println("Gaji Lembur: " + gajiLembur);
        System.out.println("Total Gaji: " + totalGaji);
        input.close();
    }
}
