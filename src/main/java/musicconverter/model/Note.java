
package musicconverter.model;

public class Note {

    private String step;
    private int alter;
    private int octave;
    private int duration;
    private String type;
    private boolean rest;
    private boolean chord;
    private boolean tieStart;
    private boolean tieStop;
    private boolean grace;

    public Note(String step, int alter, int octave,
                int duration, String type, boolean rest,
                boolean chord, boolean tieStart, boolean tieStop) {

        this.step = step;
        this.alter = alter;
        this.octave = octave;
        this.duration = duration;
        this.type = type;
        this.rest = rest;
        this.chord = chord;
        this.tieStart = tieStart;
        this.tieStop = tieStop;
        this.grace = false;
    }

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

    public boolean isTieStart() {
        return tieStart;
    }

    public boolean isTieStop() {
        return tieStop;
    }

    public boolean isGrace() {
        return grace;
    }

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

    public void setTieStart(boolean tieStart) {
        this.tieStart = tieStart;
    }

    public void setTieStop(boolean tieStop) {
        this.tieStop = tieStop;
    }

    public void setGrace(boolean grace) {
        this.grace = grace;
    }
}
