package musicconverter.converter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RhythmConverterTest {

    private RhythmConverter converter = new RhythmConverter();

    @Test
    public void testWholeNote() {
        assertEquals("whole", converter.getRhythmType(32, 8));
    }

    @Test
    public void testHalfNote() {
        assertEquals("half", converter.getRhythmType(16, 8));
    }

    @Test
    public void testQuarterNote() {
        assertEquals("quarter", converter.getRhythmType(8, 8));
    }

    @Test
    public void testEighthNote() {
        assertEquals("eighth", converter.getRhythmType(4, 8));
    }

    @Test
    public void testSixteenthNote() {
        assertEquals("sixteenth", converter.getRhythmType(2, 8));
    }

    @Test
    public void testInvalidDivisions() {
        assertThrows(IllegalArgumentException.class,
            () -> converter.getRhythmType(8, 0));
    }

    @Test
    public void testInvalidDuration() {
        assertThrows(IllegalArgumentException.class,
            () -> converter.getRhythmType(0, 8));
    }

    @Test
    public void testDottedHalfNote() {
        assertEquals("dotted-half", converter.getRhythmType(24, 8));
    }

    @Test
    public void testDottedQuarterNote() {
        assertEquals("dotted-quarter", converter.getRhythmType(12, 8));
    }

    @Test
    public void testDottedEighthNote() {
        assertEquals("dotted-eighth", converter.getRhythmType(6, 8));
    }

    @Test
    public void testQuarterRest() {
        assertEquals("quarter",
            converter.getRestRhythmType(8, 8));
    }

    @Test
    public void testHalfRest() {
        assertEquals("half",
            converter.getRestRhythmType(16, 8));
    }

    @Test
    public void testEighthRest() {
        assertEquals("eighth",
            converter.getRestRhythmType(4, 8));
    }
}