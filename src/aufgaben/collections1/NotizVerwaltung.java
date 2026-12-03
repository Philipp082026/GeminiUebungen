package aufgaben.collections1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class NotizVerwaltung {
    
    private Collection<String> notizen;
    
    public NotizVerwaltung() {
        this.notizen = new ArrayList<>();
    }
    // Objektmethoden
    public void hinzufuegen(String notiz) {
        if (notiz != null && !(notiz.isEmpty())) // prüft zuerst ob überhaupt die Referenzvariable auf ein echtes String-Objekt (!=null) im Arbeitsspeicher zeigt, wenn notiz == null, dann existiert kein Textobjekt
            this.notizen.add(notiz);             // mit !notiz.isEmpty() wird überprüft ob das String-Objekt Zeichen enthält. Der UND-Operator deshalb, weil beim ODER-Operator, wenn notiz == null, das Programm bei der isEmpty()-Abfrage
    }                                            // abstürzt. So greift dagegen die Kurzschlussauswertung, sobald notiz != null false ergibt, wird die if-Abfrage beendet und die isEmpty()-Methode wird gar nicht mehr aufgerufen
    public int anzahl() {
        return this.notizen.size();
    }
    public void alleAusgeben() {
        for (String notiz : this.notizen) {
            System.out.println("- " + notiz);
        }
    }
    public int entferneKurzeNotizen(int minLaenge) {
        Iterator<String> lesezeichen = this.notizen.iterator(); // Lesezeichen, mit dem jedes Element der Liste einmal angeschaut/durchlaufen werden kann
        int count = 0;
        while (lesezeichen.hasNext()) {
            String notiz = lesezeichen.next();
            if (notiz.length() < minLaenge) {
                lesezeichen.remove();
                count++;
            }
        }
        return count;
    }    
}
