/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pratikum18Mei2026;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class MainPembayaran {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pembayaran pembayaran =null;
        
        System.out.println("----Sistem Pembayaran Toko Online-----");
        System.out.println("Masukkan Id Transasksi = ");
        String id= scanner.nextLine();
        
        System.out.print("Masukkan jumlah bayar : ");
        double jumlah = scanner.nextDouble();
        
        System.out.println("Pilih metode Pembayaran : ");
        System.out.println("1.Transfer Bank");
        System.out.println("2.Kartu Kredit");
        System.out.println("3.E-Wallet");
        System.out.print("Pilihan metode pembayaran Anda (1/2/3) : ");
        int pilihan=scanner.nextInt();
        scanner.nextLine();
        
        switch(pilihan){
            case 1 : System.out.println("Metode Transfer Pembayaran ");
            System.out.print("Masukkan nama Bank Tujuan =  ");
            String bank=scanner.nextLine();
            pembayaran = new PembayaranTransfer(bank,jumlah,id);
            break;
            case 2 : System.out.println("Metode kartu Kredit ");
            System.out.print("Masukkan nomor kartu Tujuan =  ");
            String nomor=scanner.nextLine();
            pembayaran = new PembayaranKartuKredit(nomor,jumlah,id);
            break;
            case 3 : System.out.println("Metode pembayaran E-wallet ");
            System.out.print("Masukkan nama wallet Tujuan =  ");
            String ewallet=scanner.nextLine();
            pembayaran = new PembayaranEwallet(jumlah,id,ewallet);
            break;
        }
    
    }
    

