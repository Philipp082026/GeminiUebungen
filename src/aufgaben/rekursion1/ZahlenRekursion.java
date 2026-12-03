package aufgaben.rekursion1; // Direkte lineare Rekursion mit Zahlen

public class ZahlenRekursion {
    
    public static long summeBis(final long n) {
        if (n <= 0) // Basisfall
            return (long) 0; 
        return n + summeBis(n - 1);
    }
    public static long potenz(final long basis, final int exponent) {
        if (exponent < 0) 
            throw new IllegalArgumentException("Exponent darf nicht negativ sein!");
        if (exponent == 0) // Basisfall
            return 1; 
        return basis * potenz(basis, exponent - 1);
    }
    public static int quersumme(final int n) {
        if (n < 0)
            throw new IllegalArgumentException("Zahl darf nicht negativ sein!");
        if (n < 10) // Basisfall
            return n;
        return (n % 10) + quersumme(n / 10);
    }
    public static String countdownText(final int n) {
        if (n <= 0) // Basisfall
            return "Start!";
        return n + ", " + countdownText(n - 1);
    }
}
