package musicconverter.model;

import java.util.List;

public class MusicXMLData {

    private List<Measure> measures;
    private int keySignature;
    private int divisions;
    private int beats;
    private int beatType;

    public MusicXMLData(List<Measure> measures, int keySignature,
                        int divisions, int beats, int beatType) {
        this.measures = measures;
        this.keySignature = keySignature;
        this.divisions = divisions;
        this.beats = beats;
        this.beatType = beatType;
    }

    public List<Measure> getMeasures() {
        return measures;
    }

    public int getKeySignature() {
        return keySignature;
    }

    public int getDivisions() {
        return divisions;
    }

    public int getBeats() {
        return beats;
    }

    public int getBeatType() {
        return beatType;
    }

    public void setKeySignature(int keySignature) {
        this.keySignature = keySignature;
    }
}