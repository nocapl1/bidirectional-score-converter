
package musicconverter.converter;

import musicconverter.parser.MusicXMLParser;
import musicconverter.model.MusicXMLData;

import org.junit.jupiter.api.Test;

import org.w3c.dom.Document;

import java.io.FileInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class JianpuConverterIntegrationTest {

    @Test
    public void testConvertMozartMusicXML() throws Exception {

        //Create the parser
        MusicXMLParser parser = new MusicXMLParser();

        //Open MusicXML file
        InputStream inputStream =
            new FileInputStream("MozartPianoSonata.musicxml");

        //Parse the XML
        Document document = parser.parse(inputStream);

        //Extract music data
        MusicXMLData musicXMLData =
            parser.extractMusicXMLData(document);

        //Convert music into jianpu
        JianpuConverter converter = new JianpuConverter();

        String result = converter.convert(musicXMLData);

        //Check that conversion produced output
        assertNotNull(result);
        assertFalse(result.isEmpty());

        //Check that grace notes are included
        assertTrue(result.contains("("),
            "Converted output should contain grace notes.");

        //Display converted result
        System.out.println("Mozart Jianpu Output:");
        System.out.println(result);
    }
}