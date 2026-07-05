/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum18Mei2026;

/**
 *
 * @author acer
 */
public class PembayaranKartuKredit extends Pembayaran {
    private String nomorKartu;
    private String jumlahBayar;
    private String idTransaksi;

    public PembayaranKartuKredit(String nomorKartu) {
        this.nomorKartu = nomorKartu;
    }

    PembayaranKartuKredit(String bank, double jumlah, String id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public String getNomorKartu() {
        return nomorKartu;
    }

    public void setNomorKartu(String nomorKartu) {
        this.nomorKartu = nomorKartu;
    }
    
    @Override
    public void prosesPembayaran(){
        System.out.println("pembayaran Melalui E-Wallet");
        System.out.println("Nomor Kartu kredit: "+nomorKartu);
        System.out.println("Id Transaksi: "+idTransaksi);
        System.out.println("Jumlah Bayar: "+jumlahBayar);
}
}
    
