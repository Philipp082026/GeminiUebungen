package aufgaben.rekursion2;

public class TextUndPingPong {
    
    public static String umdrehen(final String text) { // Text wird rückwärts aufgeschrieben
        if (text.length() <= 1) // Basisfall
            return text;
        return umdrehen(text.substring(1)) + text.charAt(0);
    }
    public static int zaehleZeichen(final String text, final char gesucht) {
        if (text == null || text.isEmpty())  // Basisfall
            return 0;
        if (text.charAt(0) == gesucht)  // prüft ob der gesuchte char an der Indexstelle 0 ist
            return 1 + zaehleZeichen(text.substring(1), gesucht);
        else 
            return 0 + zaehleZeichen(text.substring(1), gesucht);          
    }
    public static String spielerA(final int zuege) { // bildet mit der Methode spielerB ein wechselseitiges PingPong-Muster
        if (zuege <= 0) 
            return "Ende";
        return "A-" + spielerB(zuege - 1);
    }
    public static String spielerB(final int zuege) {
        if (zuege <= 0) 
            return "Ende";
        return "B-" + spielerA(zuege - 1);
    }
}
