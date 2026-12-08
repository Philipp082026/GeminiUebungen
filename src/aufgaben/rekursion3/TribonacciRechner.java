package aufgaben.rekursion3;

import java.util.HashMap;
import java.util.Map;

public class TribonacciRechner {
    
    private long letzteAufrufanzahl = 0;

    public long tribonacciNaiv(final int n) {
        if (n < 1) {
            throw new IllegalArgumentException("n muss >= 1 sein!");
        }
        this.letzteAufrufanzahl = 0;
        return this.berechneNaiv(n);
    }
    private long berechneNaiv(final int n) {
        this.letzteAufrufanzahl++;
        if (n == 1 || n == 2) {
            return 1;
        }
        if (n == 3) {
            return 2;
        }
        return this.berechneNaiv(n - 1) + this.berechneNaiv(n - 2) + this.berechneNaiv(n - 3);
    }
    
    public long tribonacciMitCache(final int n) {
        if (n < 1) {
            throw new IllegalArgumentException("n muss >= 1 sein!");
        }
        this.letzteAufrufanzahl = 0;
        final Map<Integer, Long> cache = new HashMap<>();
        return this.berechneMitCache(n, cache);
    }
    private long berechneMitCache(final int n, final Map<Integer, Long> cache) {
        this.letzteAufrufanzahl++;
        if (n == 1 || n == 2) {
            return 1;
        }
        if (n == 3) {
            return 2;
        }
        if (cache.containsKey(n)) {
            return cache.get(n);
        }
        final long ergebnis = this.berechneMitCache(n - 1, cache) + this.berechneMitCache(n - 2, cache) + this.berechneMitCache(n - 3, cache);
        cache.put(n, ergebnis);
        return ergebnis;
    }
    
    public long tribonacciIterativ(final int n) {
        if (n == 1 || n == 2)
            return 1L;
        if ( n == 3)
            return 2L;
        int n1 = 1;
        int n2 = 1;
        int n3 = 2;
        int current = 4;
        int result = 0;
        
        while (current <= n) {
            result = n1 + n2 + n3;
            n1 = n2;
            n2 = n3;
            n3 = result;
            current++;
        }
        return result;
    }
    public long getLetzteAufrufanzahl() {
        return this.letzteAufrufanzahl;
    }
}
