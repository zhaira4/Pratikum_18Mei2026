/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum18Mei2026;

/**
 *
 * @author acer
 */
public class PembayaranEwallet extends Pembayaran {
    private String namaWallet;
    public PembayaranEwallet(double jumlahBayar,String idTransaksi,String namaWallet) {
        super(jumlahBayar,idTransaksi);
        this.namaWallet = namaWallet;
        
    }

    PembayaranEwallet(String bank, double jumlah, String id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    public String getNamaWallet(){
        return namaWallet;
    }
    public void setNamaWallet(){
        this.namaWallet=namaWallet;
    }
    @Override
    public void prosesPembayaran(){
        System.out.println("pembayaran Melalui E-Wallet");
        System.out.println("E-Wallet: "+namaWallet);
        System.out.println("Id Transaksi: "+idTransaksi);
        System.out.println("Jumlah Bayar: "+jumlahBayar);
    }   
}
