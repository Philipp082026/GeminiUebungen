package aufgaben.rekursion3; // Verzweigte Rekursion, Aufrufzähler & Memoisierung

public class TribonacciTest {

    public static void main(String[] args) {
        
        TribonacciRechner rechner = new TribonacciRechner();

        long naiv12 = rechner.tribonacciNaiv(12);
        System.out.printf("t(12) naiv:     %d (Aufrufe: %d)%n", naiv12, rechner.getLetzteAufrufanzahl());

        long cache12 = rechner.tribonacciMitCache(12);
        System.out.printf("t(12) Cache:    %d (Aufrufe: %d)%n", cache12, rechner.getLetzteAufrufanzahl());

        long cache20 = rechner.tribonacciMitCache(20);
        System.out.printf("t(20) Cache:    %d (Aufrufe: %d)%n", cache20, rechner.getLetzteAufrufanzahl());

        long iter20 = rechner.tribonacciIterativ(20);
        System.out.printf("t(20) iterativ: %d%n", iter20);

    }

}
