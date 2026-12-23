package musicconverter.converter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class KeySignatureConverterTest {

    @Test
    public void testCmajor() {
        KeySignatureConverter converter = new KeySignatureConverter();

        assertEquals(60, converter.getTonicMidi(0));
    }

    @Test
    public void testGmajor() {
        KeySignatureConverter converter = new KeySignatureConverter();

        assertEquals(67, converter.getTonicMidi(1));
    }

    @Test
    public void testDmajor() {
        KeySignatureConverter converter = new KeySignatureConverter();

        assertEquals(62, converter.getTonicMidi(2));
    }

    @Test
    public void testAmajor() {
        KeySignatureConverter converter = new KeySignatureConverter();

        assertEquals(69, converter.getTonicMidi(3));
    }

    @Test
    public void testFmajor() {
        KeySignatureConverter converter = new KeySignatureConverter();

        assertEquals(65, converter.getTonicMidi(-1));
    }

    @Test
    public void testBFlatMajor() {
        KeySignatureConverter converter = new KeySignatureConverter();

        assertEquals(70, converter.getTonicMidi(-2));
    }

    @Test
    public void testInvalidKeySignature() {
        KeySignatureConverter converter = new KeySignatureConverter();

        assertThrows(
            IllegalArgumentException.class,
            () -> converter.getTonicMidi(8)
        );
    }
}