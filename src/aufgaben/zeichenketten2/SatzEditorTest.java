package aufgaben.zeichenketten2; // StringBuilder – Bearbeiten & Suchen: indexOf, lastIndexOf, insert, delete, replace, substring

public class SatzEditorTest {

    public static void main(String[] args) {
        
        SatzEditor ed = new SatzEditor("Dies ein sehr schwerer Test ist ein Test.");
        ed.einfuegenVor("ein", "ist ");
        System.out.println("Nach insert:      " + ed);
        ed.loescheBereich("sehr", "Test");
        System.out.println("Nach delete:      " + ed);
        ed.ersetzeErstes("Test", "Beispiel");
        System.out.println("Nach replace:     " + ed);
        System.out.println("Ab letztem 'ein': " + ed.holeAbLetztem("ein"));

    }

}
