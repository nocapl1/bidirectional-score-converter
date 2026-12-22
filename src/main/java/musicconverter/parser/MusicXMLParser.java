package musicconverter.parser;

import org.w3c.dom.*;

import javax.xml.parsers.*;
import java.io.*;
import org.xml.sax.*;

import musicconverter.model.Note;
import java.util.ArrayList;
import java.util.List;

public class MusicXMLParser {

    //Receive contents of uploaded file
    public Document parse(InputStream inputStream)
            throws ParserConfigurationException, SAXException, IOException {

        //XML parser configuration
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

        //XML security settings
        //Allow DOCTYPE declarations, but block external entity access
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", false);
        factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);

        factory.setXIncludeAware(false);
        factory.setExpandEntityReferences(false);

        //Reads & parses the XML
        DocumentBuilder builder = factory.newDocumentBuilder();

        Document document = builder.parse(inputStream);

        //Cleans up XML document structure
        document.getDocumentElement().normalize();

        return document;
    }

    //Extracts all notes from the MusicXML document
    public List<Note> extractNotes(Document document) {

        List<Note> notes = new ArrayList<>();

        //Find note elements
        NodeList noteElements = document.getElementsByTagName("note");

        //Loops through each note
        for (int i = 0; i < noteElements.getLength(); i++) {

            Element noteElement = (Element) noteElements.item(i);

            //If there is a rest
            boolean rest = noteElement.getElementsByTagName("rest").getLength() > 0;

            String step = null;
            int alter = 0;
            int octave = 0;

            //Otherwise, not rest, get element
            if (!rest) {

                //Extract pitch information:step, alter, and octave
                Element pitch = (Element) noteElement.getElementsByTagName("pitch").item(0);

                step = pitch.getElementsByTagName("step").item(0).getTextContent();

                //Alter is optional in MusicXML
                if (pitch.getElementsByTagName("alter").getLength() > 0) {
                    alter = Integer.parseInt(
                        pitch.getElementsByTagName("alter").item(0).getTextContent()
                    );
                }

                octave = Integer.parseInt(
                    pitch.getElementsByTagName("octave").item(0).getTextContent()
                );
            }

            //Extract duration
            int duration = 0;

            if (noteElement.getElementsByTagName("duration").getLength() > 0) {
                duration = Integer.parseInt(
                    noteElement.getElementsByTagName("duration").item(0).getTextContent()
                );
            }

            //Extract note type
            String type = null;

            if (noteElement.getElementsByTagName("type").getLength() > 0) {
                type = noteElement.getElementsByTagName("type").item(0).getTextContent();
            }

            //Create a Note object
            Note note = new Note(step, alter, octave, duration, type, rest);

            //Adds to list
            notes.add(note);
        }

        return notes;
    }

    //Extracts the key signature from the MusicXML
    public int extractKeySignature(Document document) {

        //Find key element
        NodeList keyElements = document.getElementsByTagName("key");

        //Check if a key signature
        if (keyElements.getLength() == 0) {
            return 0;
        }

        Element key = (Element) keyElements.item(0);

        //Get the number of sharps/flats
        NodeList fifthsElements = key.getElementsByTagName("fifths");

        if (fifthsElements.getLength() == 0) {
            return 0;
        }

        return Integer.parseInt(fifthsElements.item(0).getTextContent());
    }
}