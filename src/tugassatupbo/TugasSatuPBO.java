/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugassatupbo;

import java.util.Scanner;

/**
 *
 * @author sabri
 */
public class TugasSatuPBO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Tiket[] daftarTiket = new Tiket[100];
        int jumlahTiket = 0;
        int nomorInput = 1;
        
        System.out.println("=== TERMINAL LOKET OOP TIX ===");
        
        String lanjut = "y";
        while(lanjut.equalsIgnoreCase("y")){
            System.out.println("--- Input tiket ke-" + nomorInput);
            System.out.print("Kode Booking (Awali 'TIX') : ");
            String kodeTiket = sc.nextLine();
            System.out.print("Tanggal (DD/MM/YYY)        : ");
            String tanggal = sc.nextLine();
            System.out.print("Waktu Keberangkatan        : ");
            String waktu = sc.nextLine();
            System.out.print("Stasiun Tujuan             : ");
            String tujuan = sc.nextLine();
            System.out.print("Harga Dasar (Rp)           : ");
            String harga = sc.nextLine();
            System.out.print("Kelas (1=Eko, 2=Eks, 3=Lux): ");
            String inpKelas = sc.nextLine();
            
            try{
                double hargaAwal = Double.parseDouble(harga);
                int kelas = Integer.parseInt(inpKelas);
                
                Jadwal jadwal = new Jadwal(tanggal,waktu,tujuan);
                Tiket tiket = null;
                if(kelas == 1){
                    tiket = new TiketEkonomi(kodeTiket,jadwal,hargaAwal);
                } else if(kelas == 2){
                    tiket = new TiketEksekutif(kodeTiket,jadwal,hargaAwal);
                } else if(kelas == 3){
                    tiket = new TiketLuxury(kodeTiket,jadwal,hargaAwal);
                }
                
                daftarTiket[jumlahTiket] = tiket;
                jumlahTiket++;
                nomorInput++;
                System.out.println("[INPO] Tiket Berhasil Diterbitkan");
            } catch (NumberFormatException e) {
                System.out.println("[ERROR SYSTEM] Input harga/kelas harus berupa angka!!");
            } catch (DataTiketInvalidException e){
                System.out.println(e.getMessage());
            }
            
            System.out.print("Cetak tiket lain? (y/n) : ");
            lanjut = sc.nextLine();
            System.out.println("");
        }
        
        System.out.println("\n=====================");
        System.out.println("  REKAPTULASI TIKET  ");
        System.out.println("=====================");
        
        if(jumlahTiket == 0){
            System.out.println("Belum ada tiket yang diterbitkan");
        } else {
            for(int i=0; i<jumlahTiket; i++){
                Tiket t = daftarTiket[i];
                System.out.println("Kode Booking : " + t.getKodeTiket());
                System.out.println("Jadwal       : " + t.getJadwal().getJadwal());
                System.out.println("Total Harga  : " + t.totalHarga());
                
                if(t instanceof LayananEksklusif){
                    LayananEksklusif le = (LayananEksklusif) t;
                    System.out.println("Fasilitas    : "+ le.getFasilitasPlus());
                }
                System.out.println("----------------------------");
            }
        }
        System.out.println("Sesi Loket Diakhiri ;)");
        
    }
    
}
