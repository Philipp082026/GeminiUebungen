package aufgaben.exceptions6; // *Fokus:* *try-catch-finally* *, Rollback bei Fehler in Teilschritten, Aufräumarbeiten* / finally als Statuswiederherstellung (Geldtransfer) / mehrere try Blöcke ineinander geschachtelt

public class BankService {
    
    public static void ueberweisen(GiroKonto von, GiroKonto nach, double betrag) {
        System.out.printf("Starte Ueberweisung von %.2f EUR [%s -> %s]...%n", betrag, von.getIban(), nach.getIban());
        boolean abhebungErfolgt = false;
        try {
            von.auszahlen(betrag);
            abhebungErfolgt = true;
            nach.einzahlen(betrag);
            System.out.printf("Ueberweisung ueber %.2f EUR erfolgreich abgeschlossen.%n", betrag);
        } catch (TransferFehlgeschlagenException ex) { 
            try { // try und if Blöcke können vertauscht werden, das Ergebnis wäre auf das Selbe 
                if (abhebungErfolgt) {
                    von.einzahlen(betrag);
                    System.out.printf("ROLLBACK: %.2f EUR wurden an %s zurueckgebucht!%n", betrag, von.getIban());
                }
            } catch (TransferFehlgeschlagenException ex2) {
                System.out.printf("ABBRUCH: %s%n", ex2.getMessage());
            }  
            System.out.printf("ABBRUCH: %s%n", ex.getMessage());
        } finally {
            System.out.printf("[Status nach Transaktion] %s: %.2f EUR | %s: %.2f EUR%n", von.getIban(), von.getSaldo(), nach.getIban(), nach.getSaldo());    
        }
    }   

    public static void main(String[] args) {

        GiroKonto k1 = new GiroKonto("DE01-SOURCE", 500.0); 
        GiroKonto k2 = new GiroKonto("DE02-TARGET", 100.0); 
        
        System.out.printf("=== Test 1: Erfolgreicher Transfer ===%n"); 
        ueberweisen(k1, k2, 200.0); 
        
        System.out.printf("%n=== Test 2: Fehler bei Einzahlung (Ziel gesperrt -> Rollback!) ===%n"); 
        k2.setGesperrt(true); ueberweisen(k1, k2, 100.0); 
        
        System.out.printf("%n=== Test 3: Quellkonto nicht gedeckt ===%n"); 
        ueberweisen(k1, k2, 1000.0);

    }
}
