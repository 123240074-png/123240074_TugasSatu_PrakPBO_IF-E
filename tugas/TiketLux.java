/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;

/**
 *
 * @author Lenovo
 */
public class TiketLux extends Tiket implements LayananEksklusif {
        public TiketLux(String kodeTiket, Jadwal jadwal, double hargaDasar) throws DataTiketInvalidException {
        super(kodeTiket, jadwal, hargaDasar);
    }

    @Override
    public String getFasilitasTambahan() {
        return "Makan Siang dan Kursi Sleeper";
    }

    @Override
    public double hitungHarga() {
    
            return getHargaDasar() + 150000;
    }
}
