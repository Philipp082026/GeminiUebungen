package aufgaben.collections3;

import java.util.Queue;
import java.util.LinkedList;

public class Wartezimmer {
    
    private Queue<String> warteschlange;
    
    public Wartezimmer() {
        this.warteschlange = new LinkedList<>();
    }
    // Objektmethoden
    public void anmelden(String patient) {
        this.warteschlange.offer(patient); // stellt "patient" an die "warteschlange" hinten an
        System.out.println("Angemeldet: " + patient);
    }
    public String werIstAlsNaechstes() {
        if (this.warteschlange.peek() == null)
            return "Niemand wartet";
        return this.warteschlange.peek(); // gibt den Namen des vordersten Patienten zurück ohne ihn zu löschen
    }
    public String aufrufen() {
        if (this.warteschlange.peek() == null)
            return "Wartezimmer ist leer";
        return "Bitte eintreten: " + this.warteschlange.poll(); // löscht und gibt das erste Element der "warteschlange" aus
    }
    public int anzahlWartende() {
        return this.warteschlange.size();
    }
}
