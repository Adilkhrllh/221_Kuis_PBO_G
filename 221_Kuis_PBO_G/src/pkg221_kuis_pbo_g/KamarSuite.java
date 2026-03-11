/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg221_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public class KamarSuite extends TipeKamar implements LayananEksklusif {
    public KamarSuite(String kode, Reservasi reservasi, int lamaBook)
            throws DataTidakValidException {
        super(kode, reservasi, lamaBook);
    }
    
    @Override
    public int lamaBook() {
        return lamaBook * 1000000;
    }
    
   
    @Override
    public String getFasilitas() {
        return "Sarapan Prasmanan & Akses Kolam Renang VIP";
    }
}
