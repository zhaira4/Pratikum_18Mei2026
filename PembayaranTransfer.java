/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum18Mei2026;

/**
 *
 * @author acer
 */
public class PembayaranTransfer extends Pembayaran {
    private String namaBank;
    private String jumlahBayar;
    private String idTransaksi;

    public PembayaranTransfer(String namaBank) {
        this.namaBank = namaBank;
    }

    public PembayaranTransfer(String bank, double jumlah, String id) {
        super(jumlah, id); 
        this.namaBank = bank;
    }

    public String getNamaBank() {
        return namaBank;
    }

    public void setNamaBank(String namaBank) {
        this.namaBank = namaBank;
    }

    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran Melalui Transfer Bank");
        System.out.println("Nama bank tujuan: " + namaBank);
        System.out.println("Id Transaksi: " + idTransaksi);
        System.out.println("Jumlah Bayar: " + jumlahBayar);
    }
}
    

