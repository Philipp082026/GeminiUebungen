package aufgaben.collections2; // List<E>, ArrayList<E>

public class PlaylistTest {

    public static void main(String[] args) {

        Playlist pl = new Playlist();
        System.out.println("Start: " + pl.ersterSong());
        pl.songAnhaengen("Song A");
        pl.songAnhaengen("Song B");
        pl.songAnhaengen("Song A");
        pl.songAlsNaechstes("Intro");

        System.out.println("Erster Song: " + pl.ersterSong());
        System.out.println("Song A entfernt? " + pl.entfernenNachName("Song A"));
        pl.alleSongsAnzeigen();

    }

}
