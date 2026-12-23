package musicconverter.model;

public class Note {

    private String step; //music note letter
    private int alter; //flat & sharps adjustment
    private int octave;
    private int duration;
    private String type; //note type
    private boolean rest;
    private boolean chord;

    //Constructor
    public Note(String step, int alter, int octave, int duration, String type, boolean rest, boolean chord) {

        this.step = step;
        this.alter = alter;
        this.octave = octave;
        this.duration = duration;
        this.type = type;
        this.rest = rest;
        this.chord = chord;
    }

    //Getters
    public String getStep() {
        return step;
    }

    public int getAlter() {
        return alter;
    }

    public int getOctave() {
        return octave;
    }

    public int getDuration() {
        return duration;
    }

    public String getType() {
        return type;
    }

    public boolean isRest() {
        return rest;
    }

    public boolean isChord() {
        return chord;
    }

    //Setters
    public void setStep(String step) {
        this.step = step;
    }

    public void setAlter(int alter) {
        this.alter = alter;
    }

    public void setOctave(int octave) {
        this.octave = octave;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setRest(boolean rest) {
        this.rest = rest;
    }

    public void setChord(boolean chord) {
        this.chord = chord;
    }
}