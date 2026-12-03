package aufgaben.collections4;

import java.util.HashSet;
import java.util.Set;

public class TeilnehmerMenge {
    
    private Set<String> matrikelnummer;
    
    public TeilnehmerMenge() {
        this.matrikelnummer = new HashSet<>();
    }
    // Objektmethoden
    public boolean einschreiben(String matrikelNr) {
        return this.matrikelnummer.add(matrikelNr); // fügt matrikelNr hinzu und gibt true zurück, wenn sie noch nicht in der Menge (Set) enthalten ist, ansonsten false 
    }
    public boolean istEingeschrieben(String matrikelNr) {
        return this.matrikelnummer.contains(matrikelNr); // prüft ob die matrikelNr enthalten ist
    }
    public boolean abmelden(String matrikelNr) {
        return this.matrikelnummer.remove(matrikelNr); // entfernt, wenn vorhanden (true), matrikelNr
    }
    public int anzahl() {
        return this.matrikelnummer.size();
    }  
}
