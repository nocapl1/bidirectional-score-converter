package musicconverter.parser;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;

import java.io.FileInputStream;

import static org.junit.jupiter.api.Assertions.*;

public class MusicXMLParserTest {

    @Test
    public void testParseMusicXML() throws Exception {

        MusicXMLParser parser = new MusicXMLParser();

        FileInputStream input = new FileInputStream(
            "MozartPianoSonata.musicxml"
        );

        Document document = parser.parse(input);

        assertNotNull(document);

        System.out.println("XML file parsed successfully!");
        System.out.println("Root element: " +
            document.getDocumentElement().getNodeName());

        input.close();
    }
}