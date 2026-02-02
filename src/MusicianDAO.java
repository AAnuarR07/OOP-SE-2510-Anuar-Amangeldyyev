import java.sql.*;
import java.util.ArrayList;

public class MusicianDAO {

    public void addMusician(Musician musician) {
        String sql = "INSERT INTO musicians (person_name, musician_type, instrument) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, musician.getPersonName());

            if (musician instanceof Rocker) {
                Rocker rocker = (Rocker) musician;
                pstmt.setString(2, "Rocker");
                pstmt.setString(3, rocker.getInstrument());
            } else {
                pstmt.setString(2, "Musician");
                pstmt.setString(3, null);
            }

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Musician added: " + musician.getPersonName());
            }

        } catch (SQLException e) {
            System.err.println("Error adding musician: " + e.getMessage());
        }
    }

    public ArrayList<Musician> getAllMusicians() {
        ArrayList<Musician> musicians = new ArrayList<>();
        String sql = "SELECT * FROM musicians";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String name = rs.getString("person_name");
                String type = rs.getString("musician_type");
                String instrument = rs.getString("instrument");

                if ("Rocker".equals(type) && instrument != null) {
                    musicians.add(new Rocker(name, instrument));
                } else {
                    musicians.add(new Musician(name));
                }
            }

            System.out.println("Retrieved " + musicians.size() + " musicians from database");

        } catch (SQLException e) {
            System.err.println("Error retrieving musicians: " + e.getMessage());
        }

        return musicians;
    }

    public void updateRockerInstrument(String name, String newInstrument) {
        String sql = "UPDATE musicians SET instrument = ? WHERE person_name = ? AND musician_type = 'Rocker'";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newInstrument);
            pstmt.setString(2, name);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Rocker instrument updated: " + name + " → " + newInstrument);
            } else {
                System.out.println("Rocker not found: " + name);
            }

        } catch (SQLException e) {
            System.err.println("Error updating rocker: " + e.getMessage());
        }
    }

    public void deleteMusician(String name) {
        String sql = "DELETE FROM musicians WHERE person_name = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Musician deleted: " + name);
            } else {
                System.out.println("Musician not found: " + name);
            }

        } catch (SQLException e) {
            System.err.println("Error deleting musician: " + e.getMessage());
        }
    }
}