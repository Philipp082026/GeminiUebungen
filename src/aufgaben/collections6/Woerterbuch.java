package aufgaben.collections6;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Woerterbuch {
    
    private Map<String, String> eintraege;
    
    public Woerterbuch(boolean sortiert) {
        if (sortiert)
            this.eintraege = new TreeMap<>();
        else 
            this.eintraege = new HashMap<>();
    }
    // Objektmethoden
    public void eintragen(String deutsch, String englisch) {
        this.eintraege.put(deutsch, englisch); // Schlüssel-Werte-Paar wird gespeichert, wenn  Schlüssel schon vorhanden, dann wird der jeweilige Wert überschrieben
    }
    public String uebersetzen(String deutsch) {
        if (this.eintraege.get(deutsch) == null) 
            return "Unbekannt";
        return this.eintraege.get(deutsch);
    }
    public void alleEintraegeAusgeben() {
        for (Map.Entry<String, String> eintrag : this.eintraege.entrySet()) {
            System.out.printf("%s -> %s%n", eintrag.getKey(), eintrag.getValue());
        }
    }
}
