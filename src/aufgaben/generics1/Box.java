package aufgaben.generics1;

public class Box<T> { // T steht als Platzhalter für einen beliebigen Objekttyp (keine primitiven Typen, dadurch keine typecasts mehr notwendig)
    
    private T inhalt;
    
    public Box(T inhalt) {
        this.inhalt = inhalt;
    }
    // Objektmethoden
    public T getInhalt() {
        return this.inhalt;
    }
    public void setInhalt(T inhalt) {
        this.inhalt = inhalt;
    }
    public boolean istLeer() {
        return (this.inhalt == null);
    }
    @Override
    public String toString() {
        return "Box[" + this.inhalt + "]";
    }
}
