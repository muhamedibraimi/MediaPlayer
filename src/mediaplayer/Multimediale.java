/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediaplayer;

/**
 *
 * @author jacop
 */
public abstract class Multimediale {
    protected String titolo;
    
    public Multimediale(String titolo){
        this.titolo=titolo;
    }
    public String getTitolo(){
        return titolo;
    }
}
