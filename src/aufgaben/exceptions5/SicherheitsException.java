package aufgaben.exceptions5;

public class SicherheitsException extends Exception { // Checked Exception
    
    public SicherheitsException(String nachricht) {
        super(nachricht);
    }
}
