package musicconverter.converter;

import musicconverter.model.Note;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PitchConverterTest {

    @Test
    public void testC4() {
        Note note = new Note("C", 0, 4, 4, "quarter",
                false, false, false, false);

        PitchConverter converter = new PitchConverter();

        assertEquals(60, converter.toMidi(note));
    }

    @Test
    public void testD4() {
        Note note = new Note("D", 0, 4, 4, "quarter",
                false, false, false, false);

        PitchConverter converter = new PitchConverter();

        assertEquals(62, converter.toMidi(note));
    }

    @Test
    public void testCSharp4() {
        Note note = new Note("C", 1, 4, 4, "quarter",
                false, false, false, false);

        PitchConverter converter = new PitchConverter();

        assertEquals(61, converter.toMidi(note));
    }

    @Test
    public void testRest() {
        Note note = new Note(null, 0, 0, 4, "quarter",
                true, false, false, false);

        PitchConverter converter = new PitchConverter();

        assertEquals(-1, converter.toMidi(note));
    }

    @Test
    public void testG4() {
        Note note = new Note("G", 0, 4, 4, "quarter",
                false, false, false, false);

        PitchConverter converter = new PitchConverter();

        assertEquals(67, converter.toMidi(note));
    }

    @Test
    public void testBFlat4() {
        Note note = new Note("B", -1, 4, 4, "quarter",
                false, false, false, false);

        PitchConverter converter = new PitchConverter();

        assertEquals(70, converter.toMidi(note));
    }
}