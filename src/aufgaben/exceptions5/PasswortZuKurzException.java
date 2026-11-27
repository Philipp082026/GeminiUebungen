package aufgaben.exceptions5;

public class PasswortZuKurzException extends SicherheitsException { // Checked Exception
    
    private final int aktuelleLaenge;
    
    public PasswortZuKurzException(int aktuelleLaenge) {
        super("Passwort zu kurz (Laenge: " + aktuelleLaenge + ", Minimum: 8 Zeichen!");
        this.aktuelleLaenge = aktuelleLaenge;
    }
    
    public int getAktuelleLaenge() {
        return this.aktuelleLaenge;
    }
}
