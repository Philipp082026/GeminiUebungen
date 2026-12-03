package aufgaben.collections2;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    
    private List<String> songs;
    
    public Playlist() {
        this.songs = new ArrayList<>();
    }
    // Objektmethoden
    public void songAnhaengen(String titel) {
        this.songs.add(titel); // Titel wird am Listenende hinzugefügt
    }
    public void songAlsNaechstes(String titel) {
        this.songs.add(0, titel); // Titel wird an erster Stelle eingefügt
    }
    public String ersterSong() { // gibt den Namen des ersten Titel in der Liste, sofern vorhanden, aus
        if (this.songs.isEmpty())
            return "Playlist ist leer"; 
        return this.songs.get(0);
    }
    public boolean entfernenNachName(String titel) {
        return this.songs.remove(titel); // sofern der Titel in der Liste existiert, wird er gelöscht und ein true (erfolgreich entfernt) ausgegeben
    }
    public void alleSongsAnzeigen() {
        for (int i = 0; i < this.songs.size(); i++) {
            System.out.printf("%d. %s%n", i+1, this.songs.get(i));
        }
    }

}
