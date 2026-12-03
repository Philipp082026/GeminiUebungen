package aufgaben.rekursion2; // Rekursion auf Strings & wechselseitige Rekursion

public class TextUndPingPongTest {

    public static void main(String[] args) {
        
        System.out.println("Umgedreht:      " + TextUndPingPong.umdrehen("Rekursion"));
        System.out.println("Leer gedreht:   [" + TextUndPingPong.umdrehen("") + "]");
        System.out.println("Anzahl 'A':     " + TextUndPingPong.zaehleZeichen("BANANE", 'A'));
        System.out.println("Anzahl 'X':     " + TextUndPingPong.zaehleZeichen("BANANE", 'X'));
        System.out.println("Ping-Pong A(5): " + TextUndPingPong.spielerA(5));
        System.out.println("Ping-Pong B(4): " + TextUndPingPong.spielerB(4));

    }

}
