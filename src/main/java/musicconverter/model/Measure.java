package musicconverter.model;

import java.util.List;

public class Measure {

    //Store measure and notes in that measure
    private int number;
    private List<Note> notes;

    public Measure(int number, List<Note> notes) {
        this.number = number;
        this.notes = notes;
    }

    public int getNumber() {
        return number;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }
}