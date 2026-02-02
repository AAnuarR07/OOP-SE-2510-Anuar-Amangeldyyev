import java.util.ArrayList;

public class MainDatabase {
    public static void main(String[] args) {

        System.out.println("--- JDBC ---");

        SongDAO songDAO = new SongDAO();
        MusicianDAO musicianDAO = new MusicianDAO();

        System.out.println("\n--- SONG OPERATIONS ---\n");

        System.out.println("1. CREATE");
        songDAO.addSong(new Song("Talking to the Moon"));
        songDAO.addSong(new Song("Stairway to Heaven"));

        System.out.println("\n2. READ");
        ArrayList<Song> allSongs = songDAO.getAllSongs();
        for (Song song : allSongs) {
            song.printInfo();
        }

        System.out.println("\n3. READ");
        Song foundSong = songDAO.findSongByTitle("Talking to the Moon");
        if (foundSong != null) {
            foundSong.printInfo();
        }

        System.out.println("\n4. UPDATE");
        songDAO.updateSong("Talking to the Moon", "Talking to the Moon (Slowed + Reverb)");

        System.out.println("\n5. DELETE");
        songDAO.deleteSong("Stairway to Heaven");

        System.out.println("\n6. READ");
        allSongs = songDAO.getAllSongs();
        for (Song song : allSongs) {
            song.printInfo();
        }

        System.out.println("\n\n--- MUSICIAN OPERATIONS ---\n");

        System.out.println("1. CREATE");
        musicianDAO.addMusician(new Musician("Korey Cooper"));
        musicianDAO.addMusician(new Rocker("John Cooper", "Vocal"));
        musicianDAO.addMusician(new Rocker("Jen Ledger", "Drums"));

        System.out.println("\n2. READ");
        ArrayList<Musician> allMusicians = musicianDAO.getAllMusicians();
        for (Musician musician : allMusicians) {
            musician.printMusicianInfo();
        }

        System.out.println("\n3. UPDATE");
        musicianDAO.updateRockerInstrument("John Cooper", "Voice");

        System.out.println("\n4. DELETE");
        musicianDAO.deleteMusician("Korey Cooper"); // Never delete her, that's just for example. NOT. DELETE

        System.out.println("\n5. READ");
        allMusicians = musicianDAO.getAllMusicians();
        for (Musician musician : allMusicians) {
            musician.printMusicianInfo();
        }
    }
}