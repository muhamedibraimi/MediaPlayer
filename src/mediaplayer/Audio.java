/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediaplayer;

/**
 *
 * @author jacop
 */
public class Audio extends Multimediale implements Riproducibile, RegolazioneVolume {
    private int volume;
    private int durata;
    
    public Audio(String titolo, int volume, int durata){
        super(titolo);
        this.volume=volume;
        this.durata=durata;
    }
    @Override
    public String play(){
        String ris = "";
        for(int i = 0; i< durata; i++){
            String riga = getTitolo();
            for(int j = 0; j<volume;j++){
                riga += "!";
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
        if (volume>0){
        volume--;
    }
    }
        
    
}
