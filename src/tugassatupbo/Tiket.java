package tugassatupbo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sabri
 */
public abstract class Tiket {
    private String kodeTiket;
    private Jadwal jadwal;
    private double hargaAwal;
    
    public Tiket(String kodeTiket, Jadwal jadwal, double hargaAwal) throws DataTiketInvalidException{
        if(hargaAwal <= 0){
            throw new DataTiketInvalidException("[ERROR SISTEM] Input harga harus lebih dari Rp0!!");
        }
        if(!kodeTiket.startsWith("TIX")){
            throw new DataTiketInvalidException("[DITOLAK] Kode booking wajib diawali 'TIX'!!");
        }
        this.kodeTiket = kodeTiket;
        this.jadwal = jadwal;
        this.hargaAwal = hargaAwal;
    }
    
    public abstract double totalHarga();
    
    public String getKodeTiket() { return kodeTiket; }
    public Jadwal getJadwal() { return jadwal; }
    public double getHargaAwal() { return hargaAwal; }
}
