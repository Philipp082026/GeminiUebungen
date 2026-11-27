package aufgaben.exceptions6;

public class GiroKonto {
    
    private final String iban;
    private double saldo;
    private boolean gesperrt;
    
    public GiroKonto(String iban, double saldo) {
        this.iban = iban;
        this.saldo = saldo;
        this.gesperrt = false;
    }
    // Objektmethoden
    public String getIban() {
        return this.iban;
    }
    public double getSaldo() {
        return this.saldo;
    }
    public boolean getGesperrt() {
        return this.gesperrt;
    }
    public void setGesperrt(boolean gesperrt) {
        this.gesperrt = gesperrt;
    }
    public void einzahlen(double betrag) throws TransferFehlgeschlagenException {
        if (this.gesperrt) 
            throw new TransferFehlgeschlagenException("Zielkonto " + this.iban + " ist gesperrt!");
        if (betrag <= 0)
            throw new TransferFehlgeschlagenException("Einzahlungsbetrag muss > 0 sein!");
        this.saldo = this.saldo + betrag;
    }
    public void auszahlen(double betrag) throws TransferFehlgeschlagenException {
        if (this.gesperrt)
            throw new TransferFehlgeschlagenException("Quellkonto " + this.iban + " ist gesperrt!");
        if (betrag > this.saldo) 
            throw new TransferFehlgeschlagenException("Deckung auf Quellkonto " + this.iban + " nicht ausreichend!");
        this.saldo = this.saldo - betrag;
    }
}
