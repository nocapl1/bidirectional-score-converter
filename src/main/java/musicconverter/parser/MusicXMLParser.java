package musicconverter.parser;

import org.w3c.dom.*;

import javax.xml.parsers.*;
import java.io.*;
import org.xml.sax.*;

import musicconverter.model.Note;
import java.util.ArrayList;
import java.util.List;

import musicconverter.model.Measure;
import musicconverter.model.MusicXMLData;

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
            boolean chord = noteElement.getElementsByTagName("chord").getLength() > 0;

            boolean tieStart = false;
            boolean tieStop = false;

            NodeList tieElements = noteElement.getElementsByTagName("tie");

            for (int j = 0; j < tieElements.getLength(); j++) {
                Element tie = (Element) tieElements.item(j);
                String tieType = tie.getAttribute("type");

                if (tieType.equals("start")) {
                    tieStart = true;
                } else if (tieType.equals("stop")) {
                    tieStop = true;
                }
            }

            NodeList tiedElements = noteElement.getElementsByTagName("tied");

            for (int j = 0; j < tiedElements.getLength(); j++) {
                Element tied = (Element) tiedElements.item(j);
                String tiedType = tied.getAttribute("type");

                if (tiedType.equals("start")) {
                    tieStart = true;
                } else if (tiedType.equals("stop")) {
                    tieStop = true;
                }
            }

            Note note = new Note(
                step, alter, octave, duration, type, rest,
                chord, tieStart, tieStop
            );

            note.setChord(chord);
            
            boolean grace = noteElement.getElementsByTagName("grace").getLength() > 0;

            note.setGrace(grace);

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

    //Extracts measures and their notes from the MusicXML
    public List<Measure> extractMeasures(Document document) {

        List<Measure> measures = new ArrayList<>();

        //Find all measure elements
        NodeList measureElements = document.getElementsByTagName("measure");

        //Loop through each measure
        for (int i = 0; i < measureElements.getLength(); i++) {

            Element measureElement = (Element) measureElements.item(i);

            //Get the measure number
            String numberText = measureElement.getAttribute("number");
            int number = Integer.parseInt(numberText);

            List<Note> notes = new ArrayList<>();

            //Find note elements directly inside this measure
            NodeList children = measureElement.getChildNodes();

            for (int j = 0; j < children.getLength(); j++) {

                Node child = children.item(j);

                if (child.getNodeType() == Node.ELEMENT_NODE &&
                    child.getNodeName().equals("note")) {

                    Element noteElement = (Element) child;

                    boolean rest = noteElement.getElementsByTagName("rest").getLength() > 0;

                    String step = null;
                    int alter = 0;
                    int octave = 0;

                    if (!rest) {

                        Element pitch = (Element) noteElement
                                .getElementsByTagName("pitch").item(0);

                        step = pitch.getElementsByTagName("step")
                                .item(0).getTextContent();

                        if (pitch.getElementsByTagName("alter").getLength() > 0) {
                            alter = Integer.parseInt(
                                pitch.getElementsByTagName("alter")
                                    .item(0).getTextContent()
                            );
                        }

                        octave = Integer.parseInt(
                            pitch.getElementsByTagName("octave")
                                .item(0).getTextContent()
                        );
                    }

                    int duration = 0;

                    if (noteElement.getElementsByTagName("duration").getLength() > 0) {
                        duration = Integer.parseInt(
                            noteElement.getElementsByTagName("duration")
                                .item(0).getTextContent()
                        );
                    }

                    String type = null;

                    if (noteElement.getElementsByTagName("type").getLength() > 0) {
                        type = noteElement.getElementsByTagName("type")
                                .item(0).getTextContent();
                    }

                    boolean chord = noteElement.getElementsByTagName("chord").getLength() > 0;

                    boolean tieStart = false;
                    boolean tieStop = false;

                    NodeList tieElements = noteElement.getElementsByTagName("tie");

                    for (int k = 0; k < tieElements.getLength(); k++) {
                        Element tie = (Element) tieElements.item(k);
                        String tieType = tie.getAttribute("type");

                        if (tieType.equals("start")) {
                            tieStart = true;
                        } else if (tieType.equals("stop")) {
                            tieStop = true;
                        }
                    }

                    NodeList tiedElements = noteElement.getElementsByTagName("tied");

                    for (int k = 0; k < tiedElements.getLength(); k++) {
                        Element tied = (Element) tiedElements.item(k);
                        String tiedType = tied.getAttribute("type");

                        if (tiedType.equals("start")) {
                            tieStart = true;
                        } else if (tiedType.equals("stop")) {
                            tieStop = true;
                        }
                    }

                    Note note = new Note(
                        step, alter, octave, duration, type, rest,
                        chord, tieStart, tieStop
                    );

                    note.setChord(chord);

                    boolean grace = noteElement.getElementsByTagName("grace").getLength() > 0;

                    note.setGrace(grace);
                    notes.add(note);
                }
            }

            measures.add(new Measure(number, notes));
        }

        return measures;
    }

    //Extracts the divisions value from the MusicXML document
    public int extractDivisions(Document document) {
        NodeList divisionsElements = document.getElementsByTagName("divisions");

        if (divisionsElements.getLength() == 0) {
            return 0;
        }

        return Integer.parseInt(
            divisionsElements.item(0).getTextContent()
        );
    }

    //Extracts the time signature from the MusicXML document
    public int[] extractTimeSignature(Document document) {

        NodeList timeElements = document.getElementsByTagName("time");

        if (timeElements.getLength() == 0) {
            return new int[]{4, 4};
        }

        Element time = (Element) timeElements.item(0);

        int beats = Integer.parseInt(
            time.getElementsByTagName("beats").item(0).getTextContent()
        );

        int beatType = Integer.parseInt(
            time.getElementsByTagName("beat-type").item(0).getTextContent()
        );

        return new int[]{beats, beatType};
    }

    //Extracts all relevant info from the MusicXML
    public MusicXMLData extractMusicXMLData(Document document) {

        List<Measure> measures = extractMeasures(document);
        int keySignature = extractKeySignature(document);
        int divisions = extractDivisions(document);

        int[] timeSignature = extractTimeSignature(document);
        int beats = timeSignature[0];
        int beatType = timeSignature[1];

        return new MusicXMLData(
            measures,
            keySignature,
            divisions,
            beats,
            beatType
        );
    }
}