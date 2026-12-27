
package musicconverter.converter;

import musicconverter.model.Note;
import musicconverter.model.Measure;
import musicconverter.model.MusicXMLData;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

public class JianpuConverterTest {

    private JianpuConverter converter = new JianpuConverter();

    @Test
    public void testConvertSingleMeasure() {

        List<Note> notes = new ArrayList<>();

        notes.add(new Note(
            "C", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        notes.add(new Note(
            "D", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        List<Measure> measures = new ArrayList<>();
        measures.add(new Measure(1, notes));

        MusicXMLData data = new MusicXMLData(
            measures, 0, 8, 4, 4
        );

        String result = converter.convert(data);

        assertEquals("1 2", result);
    }

    @Test
    public void testConvertMultipleMeasures() {

        List<Measure> measures = new ArrayList<>();

        List<Note> firstMeasure = new ArrayList<>();

        firstMeasure.add(new Note(
            "C", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        firstMeasure.add(new Note(
            "D", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        List<Note> secondMeasure = new ArrayList<>();

        secondMeasure.add(new Note(
            "E", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        secondMeasure.add(new Note(
            "F", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        measures.add(new Measure(1, firstMeasure));
        measures.add(new Measure(2, secondMeasure));

        MusicXMLData data = new MusicXMLData(
            measures, 0, 8, 4, 4
        );

        String result = converter.convert(data);

        assertEquals("1 2 | 3 4", result);
    }

    @Test
    public void testConvertMeasureWithRest() {

        List<Note> notes = new ArrayList<>();

        notes.add(new Note(
            "C", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        notes.add(new Note(
            null, 0, 0, 8, "quarter",
            true, false, false, false
        ));

        List<Measure> measures = new ArrayList<>();
        measures.add(new Measure(1, notes));

        MusicXMLData data = new MusicXMLData(
            measures, 0, 8, 4, 4
        );

        String result = converter.convert(data);

        assertEquals("1 0", result);
    }

    @Test
    public void testConvertDMajor() {

        List<Note> notes = new ArrayList<>();

        notes.add(new Note(
            "D", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        notes.add(new Note(
            "E", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        notes.add(new Note(
            "F", 1, 4, 8, "quarter",
            false, false, false, false
        ));

        notes.add(new Note(
            "G", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        List<Measure> measures = new ArrayList<>();
        measures.add(new Measure(1, notes));

        MusicXMLData data = new MusicXMLData(
            measures, 2, 8, 4, 4
        );

        String result = converter.convert(data);

        assertEquals("1 2 3 4", result);
    }

    @Test
    public void testConvertGMajor() {

        List<Note> notes = new ArrayList<>();

        notes.add(new Note(
            "G", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        notes.add(new Note(
            "A", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        notes.add(new Note(
            "B", 0, 4, 8, "quarter",
            false, false, false, false
        ));

        notes.add(new Note(
            "C", 0, 5, 8, "quarter",
            false, false, false, false
        ));

        List<Measure> measures = new ArrayList<>();
        measures.add(new Measure(1, notes));

        MusicXMLData data = new MusicXMLData(
            measures, 1, 8, 4, 4
        );

        String result = converter.convert(data);

        assertEquals("1 2 3 4\u0307", result);
    }
}