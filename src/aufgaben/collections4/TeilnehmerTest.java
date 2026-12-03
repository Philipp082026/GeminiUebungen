package aufgaben.collections4; // Set<E>, HashSet<E>

public class TeilnehmerTest {

    public static void main(String[] args) {
       
        TeilnehmerMenge kurs = new TeilnehmerMenge();
        System.out.println("M1001 eingeschrieben? " + kurs.einschreiben("M1001"));
        System.out.println("M1002 eingeschrieben? " + kurs.einschreiben("M1002"));
        System.out.println("M1001 nochmal?        " + kurs.einschreiben("M1001"));
        System.out.println("Anzahl: " + kurs.anzahl());
        System.out.println("M1002 dabei?          " + kurs.istEingeschrieben("M1002"));
        System.out.println("M1002 abgemeldet?     " + kurs.abmelden("M1002"));
        System.out.println("M1002 noch dabei?     " + kurs.istEingeschrieben("M1002"));
        System.out.println("Anzahl neu: " + kurs.anzahl());
        
    }

}
