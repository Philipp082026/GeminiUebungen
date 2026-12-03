package aufgaben.zeichenketten2;

public class SatzEditor {
    
    private final StringBuilder satz;
    
    public SatzEditor(String startSatz) {
        this.satz = new StringBuilder(startSatz);
    }
    // Objektmethoden
    public boolean einfuegenVor(String zielWort, String neuText) {
        if (this.satz.indexOf(zielWort) != -1) {
            this.satz.insert(this.satz.indexOf(zielWort), neuText);
            return true;
        }
        return false;
    }
    public boolean loescheBereich(String vonWort, String bisWort) {
        int start = this.satz.indexOf(vonWort);
        int ende = this.satz.indexOf(bisWort);
        if (start != -1 && ende != -1 && start < ende) {
            this.satz.delete(start, ende);
            return true;
        }
        return false;
    }
    public boolean ersetzeErstes(String alt, String neu) {
        int pos = this.satz.indexOf(alt);
        if (pos != -1) {
            this.satz.replace(pos, pos + alt.length(), neu);
            return true;
        }
        return false;    
    }
    public String holeAbLetztem(String suchtext) { // Gibt den Text, ab dem ersten Vorkommen des Teiltextes "suchtext" von rechts, von rechts nach links aus
        if (this.satz.lastIndexOf(suchtext) == -1)
            return "";
        return this.satz.substring(this.satz.lastIndexOf(suchtext)).toString();
    }
    @Override 
    public String toString() {
        return this.satz.toString();
    } 
}
