package aufgaben.exceptions6;

public class TransferFehlgeschlagenException extends Exception { // Checked Exception
    
    public TransferFehlgeschlagenException(String grund) {
        super(grund);
    }
}
