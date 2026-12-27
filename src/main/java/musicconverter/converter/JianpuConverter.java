
package musicconverter.converter;

import musicconverter.model.Note;
import musicconverter.model.Measure;
import musicconverter.model.MusicXMLData;

import java.util.ArrayList;
import java.util.List;

public class JianpuConverter {

    private MusicNoteConverter musicNoteConverter;
    private MeasureFormatter measureFormatter;

    public JianpuConverter() {

        this.musicNoteConverter = new MusicNoteConverter();
        this.measureFormatter = new MeasureFormatter();
    }

    public String convert(MusicXMLData musicXMLData) {

        List<List<String>> allMeasures = new ArrayList<>();

        int fifths = musicXMLData.getKeySignature();
        int divisions = musicXMLData.getDivisions();

        // Process each measure
        for (Measure measure : musicXMLData.getMeasures()) {

            List<String> convertedNotes = new ArrayList<>();
            List<Note> chordNotes = new ArrayList<>();

            // Process each note in the measure
            for (Note note : measure.getNotes()) {

                // Check if this note belongs to a chord
                if (note.isChord()) {

                    chordNotes.add(note);

                } else {

                    // Finish the previous group if one exists
                    if (!chordNotes.isEmpty()) {

                        if (chordNotes.size() > 1) {

                            convertedNotes.add(
                                convertChord(chordNotes, fifths, divisions)
                            );

                        } else {

                            convertedNotes.add(
                                musicNoteConverter.convertToJianpu(
                                    chordNotes.get(0), fifths, divisions
                                )
                            );
                        }

                        chordNotes.clear();
                    }

                    // Start a new group with this note
                    chordNotes.add(note);
                }
            }

            // Finish the last group in the measure
            if (!chordNotes.isEmpty()) {

                if (chordNotes.size() > 1) {

                    convertedNotes.add(
                        convertChord(chordNotes, fifths, divisions)
                    );

                } else {

                    convertedNotes.add(
                        musicNoteConverter.convertToJianpu(
                            chordNotes.get(0), fifths, divisions
                        )
                    );
                }
            }

            allMeasures.add(convertedNotes);
        }

        // Combine all measures with bar lines
        return measureFormatter.formatAllMeasures(allMeasures);
    }

    // Convert multiple simultaneous notes into one chord
    private String convertChord(
            List<Note> chordNotes, int fifths, int divisions) {

        List<String> convertedChordNotes = new ArrayList<>();

        for (Note note : chordNotes) {

            String jianpuNote =
                musicNoteConverter.convertToJianpu(
                    note, fifths, divisions
                );

            convertedChordNotes.add(jianpuNote);
        }

        return "[" + String.join("+", convertedChordNotes) + "]";
    }
}
