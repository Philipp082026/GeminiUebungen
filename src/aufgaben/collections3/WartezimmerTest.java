package aufgaben.collections3; // LinkedList<E>, Queue<E>

public class WartezimmerTest {
    
    public static void main(String[] args) {
    
    Wartezimmer wz = new Wartezimmer();
    wz.anmelden("Frau Meier");
    wz.anmelden("Herr Schulz");
    wz.anmelden("Lisa");

    System.out.println("Wartende: " + wz.anzahlWartende());
    System.out.println("Naechster (Vorschau): " + wz.werIstAlsNaechstes());
    System.out.println(wz.aufrufen());
    System.out.println(wz.aufrufen());
    System.out.println("Wartende: " + wz.anzahlWartende());
    System.out.println(wz.aufrufen());
    System.out.println(wz.aufrufen());
    System.out.println("Naechster (Vorschau): " + wz.werIstAlsNaechstes());
    
    }
}
