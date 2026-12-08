package aufgaben.collections5;

import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class Laufzeiten {
    
    private NavigableSet<Integer> sekunden;
    
    public Laufzeiten() {
        this.sekunden = new TreeSet<>();
    }
    // Objektmethoden
    public void zeitEintragen(int sek) {
        this.sekunden.add(sek); // Autoboxing int in Integer
    }
    public Integer schnellsteZeit() {
        if (this.sekunden.isEmpty()) 
            return null;
        return this.sekunden.first(); // gibt mit first() das kleinste Element zurück
    }
    public Integer langsamsteZeit() {
        if (this.sekunden.isEmpty()) 
            return null;
        return this.sekunden.last(); // gibt mit last() das größte Element zurück
    }
    public SortedSet<Integer> zeitenImBereich(int vonInkl, int bisExkl) {
        return this.sekunden.subSet(vonInkl, bisExkl);
    }
    public Integer naechstSchnellere(int zeit) {
        return this.sekunden.lower(zeit); // gibt das nächst kleinere Element von Zeit zurück (aus NavigableSet)
    }
    public Integer langsamsteEntfernen() {
        return this.sekunden.pollLast(); // aus NavigableSet
    }
    @Override
    public String toString() {
        return this.sekunden.toString();
    }
}
