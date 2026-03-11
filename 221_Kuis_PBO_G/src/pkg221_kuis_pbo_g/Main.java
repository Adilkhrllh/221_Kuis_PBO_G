/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg221_kuis_pbo_g;
import java.util.Scanner;

/**
 *
 * @author Lab Informatika
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        TipeKamar[] daftarTipeKamar = new TipeKamar[100];
        int jumlah = 0;
        int urut = 0;
        String lanjut = "y";
        
        System.out.println("=== Reservasi Kamar ===");
        
        while (lanjut.equalsIgnoreCase("y")) {
            try {
                System.out.println("\n=== Input Reservasi Kamar Ke-" + (urut+=1 ) + "===" );
                System.out.println("Kode Booking (Awali 'HTL') :");
                String kode = input.nextLine();
                
                System.out.println("NIK                        :");
                String NIK = input.nextLine();
                
                System.out.println("Nama Lengkap               :");
                String nama = input.nextLine();
                
                System.out.println("Nomor Telepoon             :");
                String noTelp = input.nextLine();
                
                System.out.println("Lama Menginap              :");
                int lamaBook = Integer.parseInt(input.nextLine());
                
                System.out.println("Tipe Kamar (1=Kamar Standar, 2=Kamar Deluxe, 3=Kamar Suite) :");
                int tipe = Integer.parseInt(input.nextLine());
                
                Reservasi reservasi = new Reservasi(NIK, nama, noTelp);
                
                TipeKamar tipekamar = null;
                
                switch (tipe) {
                    case 1 -> tipekamar = new KamarStandar(kode, reservasi, lamaBook);
                    case 2 -> tipekamar = new KamarDeluxe(kode, reservasi, lamaBook);
                    case 3 -> tipekamar = new KamarSuite(kode, reservasi, lamaBook);
                    default -> {
                    }
                }
                
                daftarTipeKamar[jumlah] = tipekamar;
                jumlah++;
                
                System.out.println("[INFO] Reservasi Telah Berhasil");
                
            } catch (DataTidakValidException e) {
                System.out.println("[DITOLAK] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n[ERROR SITEM] Input Harus Berupa Angka!!");
            }
            
            System.out.println("Reservasi Kamar Telah Berhasil");
            lanjut = input.nextLine();
        }
        
        System.out.println("==========================");
        System.out.println("\n     Reservasi Kamar      ");
        System.out.println("\n==========================");
        
        if(jumlah == 0) {
            System.out.println("Belum Reservasi");
        } else {
            for (int i = 0; i < jumlah; i++) {
                System.out.println("Kode Booking :");
                System.out.println(daftarTipeKamar[i].getKode());
                
                System.out.println("NIK : " + daftarTipeKamar[i].getReservasi());
                
                System.out.println("Total Harga : ");
                System.out.println(daftarTipeKamar[i].lamaBook());
                
                if (daftarTipeKamar[i] instanceof LayananEksklusif) {
                    LayananEksklusif l = (LayananEksklusif) daftarTipeKamar[i];
                    System.out.println("Fasilitas : " + l.getFasilitas());
                }
                
                System.out.println("-------------------------------------");
            }
        }
        
        System.out.println("Sesi Telah Berakhir");
    }
    
}
