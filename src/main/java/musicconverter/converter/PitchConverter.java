package musicconverter.converter;

import musicconverter.model.Note;

public class PitchConverter {

    public int toMidi(Note note) {

        if (note.isRest()) {
            return -1;
        }

        int basePitch = 0;

        switch (note.getStep()) {
            case "C":
                basePitch = 0;
                break;
            case "D":
                basePitch = 2;
                break;
            case "E":
                basePitch = 4;
                break;
            case "F":
                basePitch = 5;
                break;
            case "G":
                basePitch = 7;
                break;
            case "A":
                basePitch = 9;
                break;
            case "B":
                basePitch = 11;
                break;
        }

        return (note.getOctave() + 1) * 12
                + basePitch
                + note.getAlter();
    }
}