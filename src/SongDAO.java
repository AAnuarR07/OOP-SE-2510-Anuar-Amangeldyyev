import java.sql.*;
import java.util.ArrayList;

public class SongDAO {

    public void addSong(Song song) {
        String sql = "INSERT INTO songs (title) VALUES (?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, song.getTitle());
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Song added: " + song.getTitle());
            }

        } catch (SQLException e) {
            System.err.println("Error adding song: " + e.getMessage());
        }
    }

    public ArrayList<Song> getAllSongs() {
        ArrayList<Song> songs = new ArrayList<>();
        String sql = "SELECT * FROM songs";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String title = rs.getString("title");
                songs.add(new Song(title));
            }

            System.out.println("Got " + songs.size() + " songs from DB");

        } catch (SQLException e) {
            System.err.println("Error getting songs: " + e.getMessage());
        }

        return songs;
    }

    public Song findSongByTitle(String title) {
        String sql = "SELECT * FROM songs WHERE title = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, title);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("Song found: " + title);
                return new Song(rs.getString("title"));
            } else {
                System.out.println("Song not found: " + title);
            }

        } catch (SQLException e) {
            System.err.println("Error finding song: " + e.getMessage());
        }

        return null;
    }

    public void updateSong(String oldTitle, String newTitle) {
        String sql = "UPDATE songs SET title = ? WHERE title = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newTitle);
            pstmt.setString(2, oldTitle);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Song updated: " + oldTitle + " → " + newTitle);
            } else {
                System.out.println("Song for update not found: " + oldTitle);
            }

        } catch (SQLException e) {
            System.err.println("Error updating song: " + e.getMessage());
        }
    }

    public void deleteSong(String title) {
        String sql = "DELETE FROM songs WHERE title = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, title);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Song deleted: " + title);
            } else {
                System.out.println("Song for deleting not found: " + title);
            }

        } catch (SQLException e) {
            System.err.println("Error deleting song: " + e.getMessage());
        }
    }
}