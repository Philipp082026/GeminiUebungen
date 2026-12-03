package aufgaben.collections1; // (Collection<E>, Iterable<T>, iterator())

public class NotizTest {

    public static void main(String[] args) {
        
        NotizVerwaltung nv = new NotizVerwaltung();
        nv.hinzufuegen("OK");
        nv.hinzufuegen("Java Collections ueben");
        nv.hinzufuegen("Hi");
        nv.hinzufuegen("Milch kaufen");
        nv.hinzufuegen(null);
        
        System.out.println("Anzahl vorher: " + nv.anzahl());
        int geloescht = nv.entferneKurzeNotizen(5);
        System.out.println("Entfernte Notizen: " + geloescht);
        System.out.println("Verbleibende Notizen:");
        nv.alleAusgeben();
    }

}
