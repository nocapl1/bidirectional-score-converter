
package musicconverter.converter;

import musicconverter.model.Note;
import musicconverter.model.MusicXMLData;
import musicconverter.model.Measure;

public class TranspositionConverter {

    private PitchConverter pitchConverter;
    private KeySignatureConverter keySignatureConverter;

    public TranspositionConverter() {

        this.pitchConverter = new PitchConverter();
        this.keySignatureConverter = new KeySignatureConverter();
    }

    public int getSemitoneDifference(
            int originalFifths, int targetFifths) {

        int originalTonic =
            keySignatureConverter.getTonicMidi(originalFifths);

        int targetTonic =
            keySignatureConverter.getTonicMidi(targetFifths);

        return targetTonic - originalTonic;
    }

    public void transposeNote(Note note, int semitoneDifference) {

        if (note.isRest()) {
            return;
        }

        int newMidi =
            pitchConverter.toMidi(note) + semitoneDifference;

        int newOctave = (newMidi / 12) - 1;
        int pitchClass = newMidi % 12;

        String newStep;
        int newAlter;

        switch (pitchClass) {
            case 0:  newStep = "C"; newAlter = 0; break;
            case 1:  newStep = "C"; newAlter = 1; break;
            case 2:  newStep = "D"; newAlter = 0; break;
            case 3:  newStep = "D"; newAlter = 1; break;
            case 4:  newStep = "E"; newAlter = 0; break;
            case 5:  newStep = "F"; newAlter = 0; break;
            case 6:  newStep = "F"; newAlter = 1; break;
            case 7:  newStep = "G"; newAlter = 0; break;
            case 8:  newStep = "G"; newAlter = 1; break;
            case 9:  newStep = "A"; newAlter = 0; break;
            case 10: newStep = "A"; newAlter = 1; break;
            case 11: newStep = "B"; newAlter = 0; break;
            default:
                throw new IllegalStateException("Invalid pitch class.");
        }

        note.setStep(newStep);
        note.setAlter(newAlter);
        note.setOctave(newOctave);
    }

    public void transposeMusic(
            MusicXMLData musicXMLData, int targetFifths) {

        int originalFifths = musicXMLData.getKeySignature();

        int semitoneDifference = getSemitoneDifference(
            originalFifths, targetFifths
        );

        for (Measure measure : musicXMLData.getMeasures()) {

            for (Note note : measure.getNotes()) {

                transposeNote(note, semitoneDifference);
            }
        }

        musicXMLData.setKeySignature(targetFifths);
    }
}
