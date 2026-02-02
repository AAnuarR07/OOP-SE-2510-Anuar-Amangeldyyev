import java.util.ArrayList;
import java.util.Comparator;

public class Playlist {
    private String name;
    private static ArrayList<Song> songs;

    public Playlist(String name) {
        this.name = name;
        songs = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public static void addSong(Song song) {
        songs.add(song);
    }

    public void removeSong(Song song) {
        songs.remove(song);
    }

    public static ArrayList<Song> getSongs() {
        return new ArrayList<>(songs);
    }

    public Song findSong(String title) {
        for (Song song : songs) {
            if (song.getTitle().equals(title)) {
                return song;
            }
        }
        return null;
    }

    public void sortByTitle() {
        songs.sort(Comparator.comparing(Song::getTitle));
    }

    public void sortByTitleDescending() {
        songs.sort(Comparator.comparing(Song::getTitle).reversed());
    }

    public void printPlaylist() {
        System.out.println(name + ":");
        for (Song song : songs) {
            song.printInfo();
        }
    }

    public static boolean updateSong(String oldTitle, Song newSong) {
        for (int i = 0; i < songs.size(); i++) {
            if (songs.get(i).getTitle().equals(oldTitle)) {
                songs.set(i, newSong);
                return true;
            }
        }
        return false;
    }

    public static boolean removeSong(String title) {
        return songs.removeIf(s -> s.getTitle().equals(title));
    }
}