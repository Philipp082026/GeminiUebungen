package aufgaben.exceptions5;

public class BenutzerVerwaltung {
    
    // Objektmethoden
    public void pruefePasswort(String passwort) throws PasswortZuKurzException{
        if (passwort == null || passwort.length() < 8)
            throw new PasswortZuKurzException(passwort.length());
    }
    public void pruefeStatus(String benutzername) throws BenutzerGesperrtException {
        if (benutzername != null && benutzername.equalsIgnoreCase("admin_blocked")) {
           throw new BenutzerGesperrtException(benutzername);
        }
    }
    public void registriereBenutzer(String benutzername, String passwort) throws SicherheitsException { // Da diese Methode keine der Ausnahmen selbst abfängt, deklariert man im Methodenkopf throws SicherheitsException
        pruefeStatus(benutzername);
        pruefePasswort(passwort);
        System.out.printf("Benutzer '%s' erfolgreich registriert.%n", benutzername);
    }
}
