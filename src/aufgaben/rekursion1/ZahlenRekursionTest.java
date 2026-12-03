package aufgaben.rekursion1;

public class ZahlenRekursionTest {

    public static void main(String[] args) {

        System.out.println("Summe bis 5:     " + ZahlenRekursion.summeBis(5));
        System.out.println("Summe bis 0:     " + ZahlenRekursion.summeBis(0));
        System.out.println("2 hoch 10:       " + ZahlenRekursion.potenz(2, 10));
        System.out.println("5 hoch 0:        " + ZahlenRekursion.potenz(5, 0));
        System.out.println("Quersumme 4711:  " + ZahlenRekursion.quersumme(4711));
        System.out.println("Quersumme 7:     " + ZahlenRekursion.quersumme(7));
        System.out.println("Countdown 4:     " + ZahlenRekursion.countdownText(4));

        try {
            ZahlenRekursion.potenz(2, -3);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler erkannt:  " + e.getMessage());
        }

    }

}
