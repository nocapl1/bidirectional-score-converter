package musicconverter.converter;

import musicconverter.model.Note;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MusicNoteConverterTest {

    @Test
    public void testCSharp5InAMajor() {

        Note note = new Note(
            "C", 1, 5, 4, "quarter",
            false, false, false, false
        );

        MusicNoteConverter converter = new MusicNoteConverter();

        int result = converter.convertNote(note, 3);

        assertEquals(3, result);
    }

    @Test
    public void testA4InAMajor() {

        Note note = new Note(
            "A", 0, 4, 4, "quarter",
            false, false, false, false
        );

        MusicNoteConverter converter = new MusicNoteConverter();

        int result = converter.convertNote(note, 3);

        assertEquals(1, result);
    }

    @Test
    public void testD4InAMajor() {

        Note note = new Note(
            "D", 0, 4, 4, "quarter",
            false, false, false, false
        );

        MusicNoteConverter converter = new MusicNoteConverter();

        int result = converter.convertNote(note, 3);

        assertEquals(4, result);
    }

    @Test
    public void testRest() {

        Note note = new Note(
            null, 0, 0, 4, "quarter",
            true, false, false, false
        );

        MusicNoteConverter converter = new MusicNoteConverter();

        assertEquals(-1, converter.convertNote(note, 3));
    }
}