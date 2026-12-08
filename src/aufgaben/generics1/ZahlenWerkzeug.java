package aufgaben.generics1;

import java.util.List;

public class ZahlenWerkzeug {
    
    public static void druckeGroesse(List<?> liste) { /* Hinweis (Invarianz & Unbeschränkte Wildcard <?>): Würdest du hier List<Object> liste als Parameter schreiben, dürftest du wegen der Invarianz von Generics 
                                                        weder eine List<String> noch eine List<Integer> übergeben. 
                                                        Mit der unbeschränkten Wildcard List<?> („Liste eines beliebigen unbekannten Typs“) akzeptiert die Zeile jede beliebige List. */
        if (liste == null) 
            System.out.println("Liste ist null");
        else 
            System.out.println("Anzahl Elemente: " + liste.size());
    }
    public static double summiere(List<? extends Number> zahlen) {
        double summe = 0.0;
        if (zahlen == null || zahlen.isEmpty()) 
            return 0.0;
        for (Number zahl : zahlen) {
            if (zahl != null)
                summe = summe + zahl.doubleValue();
        }
        return summe;
    }

}
