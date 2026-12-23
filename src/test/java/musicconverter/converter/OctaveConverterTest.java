package musicconverter.converter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OctaveConverterTest {

    private OctaveConverter converter = new OctaveConverter();

    @Test
    public void testReferenceOctave() {
        assertEquals(0, converter.getOctaveDifference(4));
    }

    @Test
    public void testHigherOctave() {
        assertEquals(1, converter.getOctaveDifference(5));
    }

    @Test
    public void testLowerOctave() {
        assertEquals(-1, converter.getOctaveDifference(3));
    }

    @Test
    public void testTwoOctavesHigher() {
        assertEquals(2, converter.getOctaveDifference(6));
    }

    @Test
    public void testTwoOctavesLower() {
        assertEquals(-2, converter.getOctaveDifference(2));
    }
}