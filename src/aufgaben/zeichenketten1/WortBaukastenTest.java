package aufgaben.zeichenketten1; // StringBuilder – Grundlagen: append, reverse, length, toString

public class WortBaukastenTest {

    public static void main(String[] args) {

        WortBaukasten wb = new WortBaukasten();
        wb.anhaengen("Java");
        wb.anhaengen("ist");
        wb.anhaengen("stark");
        System.out.println("Text:      " + wb.ergebnis());
        System.out.println("Laenge:    " + wb.laenge());
        wb.umdrehen();
        System.out.println("Umgedreht: " + wb.ergebnis());
        System.out.println("Zahlen:    " + WortBaukasten.verbindeZahlen(1, 5));
    }

}
