/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package percobaan.pkg1;

/**
 *
 * @author user
 */
import javax.swing.JOptionPane;

public class Percobaan1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int data[][] = {
            {4, 6, 4, 2, 8, 4, 2, 10},
            {4, 6, 4, 2, 8, 4, 2, 10}
        };
        System.out.println(":");
        // Menampilkan isi array
        for (int A = 0; A < data.length; A++) {
            for (int B = 0; B < data[A].length; B++) {
                System.out.print(data[A][B] + " ");
            }
            System.out.println();
        }
        int total = 0;
        int jumlahData = 0;

        // Menghitung jumlah data
        for (int A = 0; A < data.length; A++) {
            for (int B = 0; B < data[A].length; B++) {
                jumlahData++;
                total += data[A][B];
            }
        }

        // Output hasil 
        System.out.println("Jumlah Data: " + jumlahData);
        System.out.println("Total: " + total);

        double rata = (double) total / jumlahData;
        System.out.println("\nRata-rata = " + rata);
        String nilai = JOptionPane.showInputDialog("Masukkan nilai yang dicari:");
        int cari = Integer.parseInt(nilai);
        boolean ketemu = false;
        for (int A = 0; A < data.length; A++) {
            for (int B = 0; B < data[A].length; B++) {
                if (data[A][B] == cari) {
                    int nilaiBaru = Integer.parseInt(JOptionPane.showInputDialog("Masukkan nilai baru")
                    );
                    data [A][B]=nilaiBaru;
                    ketemu = true;
                }
            }
        }
        if (!ketemu){
            System.out.println("Nilai tidak ditemukan!");
        }
        System.out.println("\nArray setelah diubah:");
        for (int A = 0; A < data.length; A++) {
            for (int B = 0; B < data[A].length; B++){
                 System.out.print(data[A][B] + " ");
        }
            System.out.println();
        }
        int jumlahGanjil = 0;
        for (int A = 0; A < data.length; A++) {
            for (int B = 0; B < data [B].length; B++) {
                if (B % 2 == 1){
                    jumlahGanjil += data[A][B];
                }
            }
        }
        System.out.println("\njumlah elemen pada kolom ganjil ="+ jumlahGanjil);
    }
}
