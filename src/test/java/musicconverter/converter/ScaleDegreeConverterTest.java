package musicconverter.converter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ScaleDegreeConverterTest {

    @Test
    public void testCMajor() {
        ScaleDegreeConverter converter = new ScaleDegreeConverter();

        assertEquals(1, converter.getScaleDegree(60, 60)); // C
        assertEquals(2, converter.getScaleDegree(62, 60)); // D
        assertEquals(3, converter.getScaleDegree(64, 60)); // E
        assertEquals(4, converter.getScaleDegree(65, 60)); // F
        assertEquals(5, converter.getScaleDegree(67, 60)); // G
        assertEquals(6, converter.getScaleDegree(69, 60)); // A
        assertEquals(7, converter.getScaleDegree(71, 60)); // B
    }

    @Test
    public void testAMajor() {
        ScaleDegreeConverter converter = new ScaleDegreeConverter();

        assertEquals(1, converter.getScaleDegree(69, 69)); // A
        assertEquals(2, converter.getScaleDegree(71, 69)); // B
        assertEquals(3, converter.getScaleDegree(73, 69)); // C#
        assertEquals(4, converter.getScaleDegree(74, 69)); // D
        assertEquals(5, converter.getScaleDegree(76, 69)); // E
        assertEquals(6, converter.getScaleDegree(78, 69)); // F#
        assertEquals(7, converter.getScaleDegree(80, 69)); // G#
    }

    @Test
    public void testChromaticNote() {
        ScaleDegreeConverter converter = new ScaleDegreeConverter();

        assertEquals(-1, converter.getScaleDegree(61, 60));
    }
}