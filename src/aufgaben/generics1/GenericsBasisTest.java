package aufgaben.generics1;

import java.util.List;

public class GenericsBasisTest {

    public static void main(String[] args) {
        
        Box<String> textBox = new Box<>("Generics");
        Box<Integer> zahlBox = new Box<>(42);

        System.out.println("------------------- 1. Generische Box --------------------");
        System.out.println(textBox + " | Leer? " + textBox.istLeer());
        textBox.setInhalt(null);
        System.out.println(textBox + " | Leer? " + textBox.istLeer());
        System.out.println(zahlBox + " | Wert + 8 = " + (zahlBox.getInhalt() + 8));

        List<Integer> ganzzahlen = List.of(10, 20, 30);
        List<Double> kommazahlen = List.of(1.5, 2.5, 3.25);
        List<String> begriffe = List.of("PECS", "Wildcard");

        System.out.println("\n--------------------- 2. Unbeschraenkte Wildcard <?> ---------------------");
        ZahlenWerkzeug.druckeGroesse(ganzzahlen);
        ZahlenWerkzeug.druckeGroesse(kommazahlen);
        ZahlenWerkzeug.druckeGroesse(begriffe);

        System.out.println("\n---------------------- 3. Producer Extends <? extends Number> --------------------");
        System.out.printf("Summe Ganzzahlen:  %.2f%n", ZahlenWerkzeug.summiere(ganzzahlen));
        System.out.printf("Summe Kommazahlen: %.2f%n", ZahlenWerkzeug.summiere(kommazahlen));

        // EXPERIMENT (Invarianz): Entferne die beiden // in der naechsten Zeile und pruefe die Fehlermeldung:
        // List<Number> nummerListe = ganzzahlen; // COMPILERFEHLER wegen Invarianz!        

    }

}
