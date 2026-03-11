/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg221_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public class Reservasi {
    private String NIK;
    private String nama;
    private String noTelp;

    public Reservasi(String NIK, String nama, String noTelp) {
        this.NIK = NIK;
        this.nama = nama;
        this.noTelp = noTelp;
    }   
    
    public String getDetailReservasi() {
        return NIK + " " + nama + " No. Telp: " + noTelp;
    }
}
