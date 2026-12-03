package aufgaben.zeichenketten1;

public class WortBaukasten {
    
    private final StringBuilder text; // final deshalb, damit die Referenzvariable "text" niemals auf ein anderes Objekt im Heap zeigen kann bzw neu ausgerichtet wird
    
    public WortBaukasten() {
        this.text = new StringBuilder();
    }
    // Objektmethoden
    public void anhaengen(String wort) {
        if (wort == null || wort.isEmpty()) 
            return;
        if (this.text.length() > 0) {
            this.text.append(" ");
        }
        this.text.append(wort);
    }
    public void umdrehen() {
        this.text.reverse(); // dreht die Zeichfolge um
    }
    public int laenge() {
        return this.text.length();
    }
    public String ergebnis() {
        return this.text.toString(); // Umwandlung in einen String     
    }
    public static String verbindeZahlen(int von, int bis) {
        StringBuilder zahlenreihe = new StringBuilder();
        for (int i = von; i < bis; i++) {
            zahlenreihe.append(i).append("-");
        }
        return zahlenreihe.append(bis).toString();
    }
}
