import com.google.gson.Gson;
import static spark.Spark.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Song song1 = new Song("Runaway");
        Song song2 = new Song("We're Not Gonna Take It");
        Song song3 = new Song("Never Fade Away");

        Playlist playlist = new Playlist("Bomb Songs");
        Playlist.addSong(song1);
        Playlist.addSong(song2);
        Playlist.addSong(song3);

        System.out.println("--- PLAYLIST ---");
        playlist.printPlaylist();

        Song found = playlist.findSong("Runaway");
        if (found != null) {
            System.out.println("\nFound Song (Playlist):");
            found.printInfo();
        }

        playlist.sortByTitleDescending();
        System.out.println("\nSorted playlist:");
        playlist.printPlaylist();

        System.out.println("\n--- MUSICIANS ---");
        Musician m1 = new Musician("Johnny Silverhand");
        Musician m2 = new Musician("Johnny Silverhand");
        Rocker m3 = new Rocker("Johnny Silverhand", "Guitar");

        m1.printMusicianInfo();
        m3.printMusicianInfo();

        System.out.println("\nEquals test: " + m1.equals(m2));
        System.out.println("HashCode test: " + (m1.hashCode() == m2.hashCode()));

        System.out.println("\n--- DATAPOOL ---");
        DataPool.addSong(song1);
        DataPool.addSong(song2);
        DataPool.addSong(song3);

        DataPool.printAllSongs();

        ArrayList<Song> filtered = DataPool.filterByTitleLength(10);
        System.out.println("\nFiltered songs:");
        for (Song song : filtered) {
            song.printInfo();
        }

        get("/songs", (req, res) -> {
            res.type("application/json");
            return Playlist.getSongs();
        }, new Gson()::toJson);

        post("/songs", (req, res) -> {
            Song s = new Gson().fromJson(req.body(), Song.class);
            Playlist.addSong(s);
            return s;
        }, new Gson()::toJson);

        /* curl -Method POST http://localhost:4567/songs `
        -Headers @{ "Content-Type"="application/json" } `
        -Body '{"title":"Archangel"}' */

        put("/songs/:title", (req, res) -> {
            String oldTitle = req.params(":title");
            Song newSong = new Gson().fromJson(req.body(), Song.class);
            Playlist.updateSong(oldTitle, newSong);
            return Playlist.getSongs();
        }, new Gson()::toJson);


        /* curl -Method PUT http://localhost:4567/songs/Runaway `
        -Headers @{ "Content-Type"="application/json" } `
        -Body '{"title":"Runaway Updated"}'
        */

        delete("/songs/:title", (req, res) -> {
            String title = req.params("title");
            Playlist.removeSong(title);
            return new Gson().toJson(Playlist.getSongs());
        });


        /*
        curl -Method DELETE http://localhost:4567/songs/Runaway `
        -Headers @{ "Content-Type"="application/json" } */
    }
}