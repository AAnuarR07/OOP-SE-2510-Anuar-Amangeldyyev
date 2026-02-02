public class Song {
    private String title;

    public Song(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void printInfo() {
        System.out.println("\t" + title);
    }

    @Override
    public String toString() {
        return title;
    }
}