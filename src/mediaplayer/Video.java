/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediaplayer;

/**
 *
 * @author jacop
 */
public class Video extends Multimediale implements Riproducibile, RegolazioneVolume, RegolazioneLuminosita {
    private int volume;
    private int durata;
    private int luminosita;

    public Video(String titolo, int volume, int durata, int luminosita) {
        super(titolo);
        this.volume = volume;
        this.durata = durata;
        this.luminosita = luminosita;
    } 
    
    @Override
    public String play() {
        String ris = "";
        for (int i = 0; i < durata; i++) {
            String riga = getTitolo();
            for (int j = 0; j < volume; j++) {
                riga += "!";
            }
            for (int j = 0; j < luminosita; j++) {
                riga += "*";
            }
            ris += riga + "\n";
        }
        return ris;
    }
    @Override
    public void alzaVolume(){
        volume++; 
    }

    @Override
    public void abbassaVolume(){
        if (volume > 0) volume--; 
    }

    @Override
    public void aumentaLuminosita(){
        luminosita++; 
    }

    @Override
    public void diminuisciLuminosita() { 
        if (luminosita > 0){
            luminosita--; 
        }
    }  
}
