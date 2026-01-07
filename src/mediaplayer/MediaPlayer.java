/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mediaplayer;

/**
 *
 * @author jacop
 */
public class MediaPlayer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Audio a = new Audio("Musica hit ", 3, 2);
        Video v = new Video("Video Cinema", 2, 3, 4);
        Immagine imm = new Immagine("Foto Macedonia", 5);
        System.out.print(a.play());
        System.out.print(v.play());
        System.out.println(imm.mostra());   
    }
    
}
