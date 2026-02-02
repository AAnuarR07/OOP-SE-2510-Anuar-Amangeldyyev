public class Rocker extends Musician {
    private String instrument;

    public Rocker(String personName, String instrument) {
        super(personName);
        this.instrument = instrument;
    }

    public String getInstrument() {
        return instrument;
    }

    public void setInstrument(String instrument) {
        this.instrument = instrument;
    }

    @Override
    public void printMusicianInfo() {
        System.out.println("Rocker Name: " + getPersonName() + "\nInstrument: " + instrument);
    }
}