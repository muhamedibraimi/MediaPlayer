/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediaplayer;

/**
 *
 * @author jacop
 */
public class Immagine extends Multimediale implements RegolazioneLuminosita{
    private int luminosita;
    
    public Immagine(String titolo, int luminosita){
        super(titolo);
        this.luminosita=luminosita;
    }
    public String mostra() {
        String riga = getTitolo();
        for (int i = 0; i < luminosita; i++) {
            riga += "*";
        }
        return riga;
    }

    @Override
    public void aumentaLuminosita(){
        luminosita++;
    }

    @Override
    public void diminuisciLuminosita(){ 
        if (luminosita > 0){ 
            luminosita--; 
        }
    }
    
}
