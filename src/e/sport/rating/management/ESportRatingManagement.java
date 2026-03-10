/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package e.sport.rating.management;

import java.util.Scanner;

/**
 *
 * @author William
 */
public class ESportRatingManagement {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Player[] daftarPemain = new Player[100];
        int ctr_arr = 0;
        
        while (true) {
            System.out.println("1. Tambah Pemain");
            System.out.println("2. Lihat Daftar Pemain");
            System.out.println("3. Urutkan Pemain (berdasarkan rating)");
            System.out.println("4. Keluar");
            
            System.out.print(">> ");
            int choice = scanner.nextInt();
            
            if (choice == 4) {
                System.out.println("Terimakasih!");
                break;
            }
            else if (choice > 4 || choice < 1) {
                System.out.println("Error");
                continue;
            }
            else {
                if (choice == 1) {
                    scanner.nextLine();
                    System.out.print("Masukkan nama pemain: ");
                    String namaPlayer = scanner.nextLine();
                    
                    
                    System.out.print("Masukkan role player: ");
                    String rolePlayer = scanner.nextLine();
                    
                    
                    System.out.print("Masukkan rating player: ");
                    double ratingPlayer = scanner.nextDouble();
                    
                    daftarPemain[ctr_arr] = new Player(namaPlayer, rolePlayer, ratingPlayer);
                    ctr_arr++;
                }
                else if (choice == 2) {
                    for (int i = 0; i < ctr_arr; i++) {
                        System.out.println("Nama   : " + daftarPemain[i].getNama());
                        System.out.println("Role   : " + daftarPemain[i].getRole());
                        System.out.println("Rating : " + daftarPemain[i].getRating());
                        System.out.println("------------------------------------");
                        System.out.println("");
                    }
                }
                else if (choice == 3) {
                    
                    for (int i = 0; i < ctr_arr; i++) {
                        for (int j = 0; j < ctr_arr - i - 1; j++) {
                            if (daftarPemain[j].getRating() > daftarPemain[j+1].getRating()) {
                                Player temp = daftarPemain[j];
                                daftarPemain[j] = daftarPemain[j+1];
                                daftarPemain[j+1] = temp;
                            }
                        }
                    }    
                    
                    for (int i = 0; i < ctr_arr; i++) {
                        System.out.println("Nama   : " + daftarPemain[i].getNama());
                        System.out.println("Role   : " + daftarPemain[i].getRole());
                        System.out.println("Rating : " + daftarPemain[i].getRating());
                        System.out.println("------------------------------------");
                        System.out.println("");
                    }
                }
            }
        }
    }
}
