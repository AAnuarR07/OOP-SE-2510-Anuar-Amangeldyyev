import java.util.ArrayList;
import java.util.Comparator;

public class DataPool {
    private static final ArrayList<Song> allSongs = new ArrayList<>();

    public static void addSong(Song song) {
        allSongs.add(song);
    }

    public static void removeSong(Song song) {
        allSongs.remove(song);
    }

    public static ArrayList<Song> getAllSongs() {
        return new ArrayList<>(allSongs);
    }

    public static Song findSong(String title) {
        for (Song song : allSongs) {
            if (song.getTitle().equals(title)) {
                return song;
            }
        }
        return null;
    }

    public static ArrayList<Song> filterByTitleLength(int minLength) {
        ArrayList<Song> result = new ArrayList<>();
        for (Song song : allSongs) {
            if (song.getTitle().length() >= minLength) {
                result.add(song);
            }
        }
        return result;
    }

    public static void sortAllSongsByTitleDescending() {
        allSongs.sort(Comparator.comparing(Song::getTitle).reversed());
    }

    public static void printAllSongs() {
        System.out.println("Songs in DataPool:");
        for (Song song : allSongs) {
            song.printInfo();
        }
    }
}