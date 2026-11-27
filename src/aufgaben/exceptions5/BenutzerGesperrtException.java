package aufgaben.exceptions5;

public class BenutzerGesperrtException extends SicherheitsException { // Checked Exception
    
    public BenutzerGesperrtException(String benutzername) {
        super(benutzername + " gesperrt!");
    }
}
