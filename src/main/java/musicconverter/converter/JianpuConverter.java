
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

            // Process each note in the measure
            for (Note note : measure.getNotes()) {

                String jianpuNote =
                    musicNoteConverter.convertToJianpu(
                        note, fifths, divisions
                    );

                convertedNotes.add(jianpuNote);
            }

            allMeasures.add(convertedNotes);
        }

        // Combine all measures with bar lines
        return measureFormatter.formatAllMeasures(allMeasures);
    }
}
