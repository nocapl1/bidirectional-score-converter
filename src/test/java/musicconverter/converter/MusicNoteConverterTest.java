
package musicconverter.converter;

import musicconverter.model.Note;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MusicNoteConverterTest {

    private MusicNoteConverter converter = new MusicNoteConverter();

    @Test
    public void testCSharpInA() {

        Note note = new Note(
            "C", 1, 5, 8, "quarter",
            false, false, false, false
        );

        assertEquals(3, converter.convertNote(note, 3));
    }

    @Test
    public void testAInA() {

        Note note = new Note(
            "A", 0, 4, 8, "quarter",
            false, false, false, false
        );

        assertEquals(1, converter.convertNote(note, 3));
    }

    @Test
    public void testDInA() {

        Note note = new Note(
            "D", 0, 4, 8, "quarter",
            false, false, false, false
        );

        assertEquals(4, converter.convertNote(note, 3));
    }

    @Test
    public void testRest() {

        Note note = new Note(
            null, 0, 0, 8, "quarter",
            true, false, false, false
        );

        assertEquals(-1, converter.convertNote(note, 0));
    }

    @Test
    public void testConvertToJianpuQuarterNote() {

        Note note = new Note(
            "C", 0, 4, 8, "quarter",
            false, false, false, false
        );

        assertEquals("1", converter.convertToJianpu(note, 0, 8));
    }

    @Test
    public void testConvertToJianpuHalfNote() {

        Note note = new Note(
            "D", 0, 4, 16, "half",
            false, false, false, false
        );

        assertEquals("2-", converter.convertToJianpu(note, 0, 8));
    }

    @Test
    public void testConvertToJianpuHigherOctave() {

        Note note = new Note(
            "C", 0, 5, 8, "quarter",
            false, false, false, false
        );

        assertEquals("1\u0307", converter.convertToJianpu(note, 0, 8));
    }

    @Test
    public void testConvertToJianpuRest() {

        Note note = new Note(
            null, 0, 0, 8, "quarter",
            true, false, false, false
        );

        assertEquals("0", converter.convertToJianpu(note, 0, 8));
    }

    @Test
    public void testChromaticNoteThrowsException() {

        Note note = new Note(
            "C", 1, 4, 8, "quarter",
            false, false, false, false
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> converter.convertToJianpu(note, 0, 8)
        );
    }
}
