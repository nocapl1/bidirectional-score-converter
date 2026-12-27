package musicconverter.converter;

import musicconverter.model.Measure;
import musicconverter.model.Note;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

public class MeasureFormatterTest {

    private MeasureFormatter formatter = new MeasureFormatter();

    @Test
    public void testFormatMeasureNumbers() {

        List<Measure> measures = new ArrayList<>();

        measures.add(new Measure(1, new ArrayList<Note>()));
        measures.add(new Measure(2, new ArrayList<Note>()));
        measures.add(new Measure(3, new ArrayList<Note>()));

        String result = formatter.formatMeasureNumbers(measures);

        assertEquals("1 | 2 | 3", result);
    }

    @Test
    public void testSingleMeasure() {

        List<Measure> measures = new ArrayList<>();

        measures.add(new Measure(1, new ArrayList<Note>()));

        String result = formatter.formatMeasureNumbers(measures);

        assertEquals("1", result);
    }

    @Test
    public void testEmptyMeasures() {

        List<Measure> measures = new ArrayList<>();

        String result = formatter.formatMeasureNumbers(measures);

        assertEquals("", result);
    }

    @Test
    public void testFormatMeasureNotes() {

        List<String> notes = List.of("1", "2", "3", "4");

        String result = formatter.formatMeasureNotes(notes);

        assertEquals("1 2 3 4", result);
    }

    @Test
    public void testFormatSingleNote() {

        List<String> notes = List.of("5");

        String result = formatter.formatMeasureNotes(notes);

        assertEquals("5", result);
    }

    @Test
    public void testFormatEmptyNotes() {

        List<String> notes = List.of();

        String result = formatter.formatMeasureNotes(notes);

        assertEquals("", result);
    }

    @Test
    public void testFormatAllMeasures() {

        List<List<String>> allMeasures = List.of(
            List.of("1", "2", "3", "4"),
            List.of("5", "6", "7", "1")
        );

        String result = formatter.formatAllMeasures(allMeasures);

        assertEquals("1 2 3 4 | 5 6 7 1", result);
    }
}