public class Musician {
    protected String personName;

    public Musician(String personName) {
        this.personName = personName;
    }

    public String getPersonName() {
        return personName;
    }

    public void printMusicianInfo() {
        System.out.println("Musician: " + personName);
    }

    @Override
    public String toString() {
        return "Musician: " + personName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Musician other = (Musician) o;
        return personName.equals(other.personName);
    }

    @Override
    public int hashCode() {
        return personName.hashCode();
    }
}