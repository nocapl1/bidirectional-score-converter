package musicconverter.converter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NoteFormatterTest {

    private NoteFormatter formatter = new NoteFormatter();

    @Test
    public void testQuarterNote() {
        assertEquals("1",
            formatter.formatNote(1, 0, "quarter"));
    }

    @Test
    public void testHalfNote() {
        assertEquals("1-",
            formatter.formatNote(1, 0, "half"));
    }

    @Test
    public void testWholeNote() {
        assertEquals("1---",
            formatter.formatNote(1, 0, "whole"));
    }

    @Test
    public void testHigherOctave() {
        assertEquals("1\u0307",
            formatter.formatNote(1, 1, "quarter"));
    }

    @Test
    public void testLowerOctave() {
        assertEquals("1\u0323",
            formatter.formatNote(1, -1, "quarter"));
    }

    @Test
    public void testEighthNote() {
        assertEquals("1\u0332",
            formatter.formatNote(1, 0, "eighth"));
    }

    @Test
    public void testSixteenthNote() {
        assertEquals("1\u0332\u0332",
            formatter.formatNote(1, 0, "sixteenth"));
    }

    @Test
    public void testDottedHalfNote() {
        assertEquals("1--",
            formatter.formatNote(1, 0, "dotted-half"));
    }

    @Test
    public void testDottedQuarterNote() {
        assertEquals("1-",
            formatter.formatNote(1, 0, "dotted-quarter"));
    }

    @Test
    public void testDottedEighthNote() {
        assertEquals("1\u0332.",
            formatter.formatNote(1, 0, "dotted-eighth"));
    }

    @Test
    public void testQuarterRest() {
        assertEquals("0",
            formatter.formatRest("quarter"));
    }

    @Test
    public void testHalfRest() {
        assertEquals("0-",
            formatter.formatRest("half"));
    }

    @Test
    public void testWholeRest() {
        assertEquals("0---",
            formatter.formatRest("whole"));
    }

    @Test
    public void testEighthRest() {
        assertEquals("0\u0332",
            formatter.formatRest("eighth"));
    }
}