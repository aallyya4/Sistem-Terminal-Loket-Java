package tugassatupbo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sabri
 */
public class TiketEkonomi extends Tiket{
    public TiketEkonomi(String kodeTiket, Jadwal jadwal, double hargaAwal) throws DataTiketInvalidException{
        super(kodeTiket,jadwal,hargaAwal);
    } 
    
    public double totalHarga(){
        return getHargaAwal();
    }
}

