package aufgaben.collections5; // SortedSet<E>, NavigableSet<E>, TreeSet<E>

public class LaufzeitenTest {

    public static void main(String[] args) {

        Laufzeiten lz = new Laufzeiten();
        lz.zeitEintragen(45);
        lz.zeitEintragen(38);
        lz.zeitEintragen(52);
        lz.zeitEintragen(41);
        lz.zeitEintragen(38); // keine Doppelungen (wegen Menge), Wert wird nicht mehr aufgenommen

        System.out.println("Alle Zeiten: " + lz);
        System.out.println("Schnellste:  " + lz.schnellsteZeit());
        System.out.println("Langsamste:  " + lz.langsamsteZeit());
        System.out.println("Bereich [40, 52): " + lz.zeitenImBereich(40, 52));
        System.out.println("Naechst schneller als 45: " + lz.naechstSchnellere(45));
        System.out.println("Entferne Langsamste: " + lz.langsamsteEntfernen());
        System.out.println("Rest: " + lz);

    }

}
