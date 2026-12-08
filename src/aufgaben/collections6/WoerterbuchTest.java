package aufgaben.collections6; // Map<K,V>, Map.Entry<K,V>, HashMap, TreeMap

public class WoerterbuchTest {

    public static void main(String[] args) {
        
        Woerterbuch wb = new Woerterbuch(true);
        wb.eintragen("Tisch", "table");
        wb.eintragen("Apfel", "apple");
        wb.eintragen("Buch", "book");
        wb.eintragen("Tisch", "desk");

        System.out.println("Tisch -> " + wb.uebersetzen("Tisch"));
        System.out.println("Stuhl -> " + wb.uebersetzen("Stuhl"));
        System.out.println("--------- Alle Eintraege -------------");
        wb.alleEintraegeAusgeben();

    }

}
