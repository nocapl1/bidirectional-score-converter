package musicconverter.converter;

import musicconverter.model.Note;

public class MusicNoteConverter {

    private PitchConverter pitchConverter;
    private KeySignatureConverter keySignatureConverter;
    private ScaleDegreeConverter scaleDegreeConverter;
    private OctaveConverter octaveConverter;
    private RhythmConverter rhythmConverter;
    private NoteFormatter noteFormatter;

    public MusicNoteConverter() {

        this.pitchConverter = new PitchConverter();
        this.keySignatureConverter = new KeySignatureConverter();
        this.scaleDegreeConverter = new ScaleDegreeConverter();
        this.octaveConverter = new OctaveConverter();
        this.rhythmConverter = new RhythmConverter();
        this.noteFormatter = new NoteFormatter();
    }

    //Convert a note into its scale degree
    public int convertNote(Note note, int fifths) {

        if (note.isRest()) {
            return -1;
        }

        int noteMidi = pitchConverter.toMidi(note);
        int tonicMidi = keySignatureConverter.getTonicMidi(fifths);

        return scaleDegreeConverter.getScaleDegree(
            noteMidi, tonicMidi
        );
    }

    //Convert a complete MusicXML note into jianpu
//Convert a complete MusicXML note into jianpu
    public String convertToJianpu(
            Note note, int fifths, int divisions) {

        //Handle grace notes first
        if (note.isGrace()) {

            int scaleDegree = convertNote(note, fifths);

            if (scaleDegree == -1) {
                throw new IllegalArgumentException(
                    "Chromatic grace notes are not supported yet."
                );
            }

            int octaveDifference = octaveConverter.getOctaveDifference(
                note.getOctave()
            );

            return noteFormatter.formatGraceNote(
                scaleDegree, octaveDifference
            );
        }

        //Handle rests
        if (note.isRest()) {

            String rhythmType = rhythmConverter.getRestRhythmType(
                note.getDuration(), divisions
            );

            return noteFormatter.formatRest(rhythmType);
        }

        //Calculate the scale degree
        int scaleDegree = convertNote(note, fifths);

        //Chromatic notes
        if (scaleDegree == -1) {
            throw new IllegalArgumentException(
                "Chromatic notes are not supported yet."
            );
        }

        //Calculate octave difference
        int octaveDifference = octaveConverter.getOctaveDifference(
            note.getOctave()
        );

        //Calculate rhythm
        String rhythmType = rhythmConverter.getRhythmType(
            note.getDuration(), divisions
        );

        //Combine everything into one jianpu symbol
        return noteFormatter.formatNote(
            scaleDegree, octaveDifference, rhythmType
        );
    }
}