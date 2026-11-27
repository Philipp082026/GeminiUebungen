package aufgaben.exceptions5;   // Mehrstufige Weiterleitung über den Call Stack – Authentifizierungs-Pipeline
                                // *Fokus:* *throws* *\-Weiterleitung über mehrere Methodenaufrufe hinweg, zentrale Fehlerbehandlung*
public class AuthSystemTest {
    
    public static void main(String[] args) {
    
        BenutzerVerwaltung auth = new BenutzerVerwaltung(); 
    
        String[][] benutzerDaten = { { "anna", "geheim123" }, { "admin_blocked", "superSicher2026" }, { "bob", "kurz" } }; 
    
        for (String[] eintrag : benutzerDaten) { 
            String user = eintrag[0]; 
            String pwd = eintrag[1]; 
            System.out.printf("--- Registrierungsversuch fuer '%s' ---%n", user); 
            try { 
                auth.registriereBenutzer(user, pwd); 
            } catch (PasswortZuKurzException ex) { 
                System.out.printf("SICHERHEITSWARNUNG: %s%n", ex.getMessage()); 
            } catch (SicherheitsException ex) { 
                System.out.printf("ZUGRIFF VERWEIGERT: %s%n", ex.getMessage()); 
            } 
        }
    }
}
