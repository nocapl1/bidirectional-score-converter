
package musicconverter.converter;

import musicconverter.model.Measure;
import musicconverter.model.MusicXMLData;
import musicconverter.model.Note;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

public class TranspositionConverterTest {

    private TranspositionConverter converter =
        new TranspositionConverter();

    @Test
    public void testCToD() {

        int difference = converter.getSemitoneDifference(0, 2);

        assertEquals(2, difference);
    }

    @Test
    public void testCToG() {

        int difference = converter.getSemitoneDifference(0, 1);

        assertEquals(7, difference);
    }

    @Test
    public void testGToC() {

        int difference = converter.getSemitoneDifference(1, 0);

        assertEquals(-7, difference);
    }

    @Test
    public void testTransposeNote() {

        Note note = new Note(
            "C", 0, 4, 8, "quarter",
            false, false, false, false
        );

        converter.transposeNote(note, 2);

        assertEquals("D", note.getStep());
        assertEquals(0, note.getAlter());
        assertEquals(4, note.getOctave());
    }

    @Test
    public void testTransposeRest() {

        Note rest = new Note(
            null, 0, 0, 8, "quarter",
            true, false, false, false
        );

        converter.transposeNote(rest, 2);

        assertEquals(true, rest.isRest());
    }

    @Test
    public void testTransposeCompleteMusic() {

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

        converter.transposeMusic(data, 2);

        assertEquals("D", notes.get(0).getStep());
        assertEquals("E", notes.get(1).getStep());
        assertEquals(2, data.getKeySignature());
    }
}

