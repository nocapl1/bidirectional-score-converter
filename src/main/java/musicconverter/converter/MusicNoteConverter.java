package musicconverter.converter;

import musicconverter.model.Note;

//Combines all 3 components
public class MusicNoteConverter {

    private PitchConverter pitchConverter;
    private KeySignatureConverter keySignatureConverter;
    private ScaleDegreeConverter scaleDegreeConverter;

    public MusicNoteConverter() {
        this.pitchConverter = new PitchConverter();
        this.keySignatureConverter = new KeySignatureConverter();
        this.scaleDegreeConverter = new ScaleDegreeConverter();
    }

    public int convertNote(Note note, int fifths) {

        //if the note is a rest
        if (note.isRest()) {
            return -1;
        }

        //Convert MusicXML note into MIDI
        int noteMidi = pitchConverter.toMidi(note);

        //Get the tonic MIDI number from key signature
        int tonicMidi = keySignatureConverter.getTonicMidi(fifths);

        //Convert the MIDI pitch into a scale degree
        return scaleDegreeConverter.getScaleDegree(
            noteMidi, tonicMidi
        );
    }
}