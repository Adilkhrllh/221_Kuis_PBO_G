/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg221_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
abstract class TipeKamar {
    protected String kode;
    protected Reservasi reservasi;
    protected int lamaBook;

    public TipeKamar(String kode, Reservasi reservasi, int lamaBook)
        throws DataTidakValidException  {
        
        if(lamaBook <= 0) {
            throw new DataTidakValidException("Lama menginap harus terisi");
        }
        
        if(kode.startsWith("HTL")){
            throw new DataTidakValidException("Kode pemesanan harus diawali (HTL) ");
        }
        
        this.kode = kode;
        this.reservasi = reservasi;
        this.lamaBook = lamaBook;
    }
    
    public String getKode() {
        return kode;
    }
    
    public String getReservasi() {
        return reservasi.getDetailReservasi();
    }
    
    public abstract int lamaBook();
}
