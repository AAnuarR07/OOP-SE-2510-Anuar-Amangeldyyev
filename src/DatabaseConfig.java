public class DatabaseConfig {
    private static final String URL = "jdbc:postgresql://localhost:5432/music_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "20070403Anuar";

    public static String getURL() {
        return URL;
    }

    public static String getUser() {
        return USER;
    }

    public static String getPassword() {
        return PASSWORD;
    }
}