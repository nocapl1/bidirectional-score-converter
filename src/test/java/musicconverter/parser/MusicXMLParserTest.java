package musicconverter.parser;

import org.junit.jupiter.api.Test;

import musicconverter.model.Note;

import java.io.FileInputStream;
import java.util.List;

import org.w3c.dom.*;

import musicconverter.model.Measure;

import musicconverter.model.MusicXMLData;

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

    @Test
    public void testExtractNotes() throws Exception {

        MusicXMLParser parser = new MusicXMLParser();

        FileInputStream input = new FileInputStream(
            "MozartPianoSonata.musicxml"
        );

        Document document = parser.parse(input);

        List<Note> notes = parser.extractNotes(document);

        //Check notes were extracted
        assertNotNull(notes);
        assertFalse(notes.isEmpty());

        //Display first note
        Note firstNote = notes.get(0);

        System.out.println("Total notes extracted: " + notes.size());
        System.out.println("First note:");
        System.out.println("Step: " + firstNote.getStep());
        System.out.println("Alter: " + firstNote.getAlter());
        System.out.println("Octave: " + firstNote.getOctave());
        System.out.println("Duration: " + firstNote.getDuration());
        System.out.println("Type: " + firstNote.getType());
        System.out.println("Is rest: " + firstNote.isRest());

        input.close();
    }

    @Test
    public void testExtractKeySignature() throws Exception {

        MusicXMLParser parser = new MusicXMLParser();

        FileInputStream input = new FileInputStream(
            "MozartPianoSonata.musicxml"
        );

        Document document = parser.parse(input);

        int fifths = parser.extractKeySignature(document);

        System.out.println("Key signature fifths: " + fifths);

        input.close();
    }

    @Test
    public void testExtractMeasures() throws Exception {

        MusicXMLParser parser = new MusicXMLParser();

        FileInputStream input = new FileInputStream(
            "MozartPianoSonata.musicxml"
        );

        Document document = parser.parse(input);

        List<Measure> measures = parser.extractMeasures(document);

        //Check that measures were extracted
        assertNotNull(measures);
        assertFalse(measures.isEmpty());

        //Display measure information
        System.out.println("Total measures: " + measures.size());

        Measure firstMeasure = measures.get(0);

        System.out.println("First measure number: " + firstMeasure.getNumber());
        System.out.println("Notes in first measure: " +
            firstMeasure.getNotes().size());

        input.close();
    }

    @Test
    public void testExtractParts() throws Exception {

        MusicXMLParser parser = new MusicXMLParser();

        FileInputStream input = new FileInputStream(
            "MozartPianoSonata.musicxml"
        );

        Document document = parser.parse(input);

        // Find all part definitions
        NodeList parts = document.getElementsByTagName("score-part");

        System.out.println("Total parts: " + parts.getLength());

        // Display each part's name
        for (int i = 0; i < parts.getLength(); i++) {

            Element part = (Element) parts.item(i);

            String id = part.getAttribute("id");

            String name = part.getElementsByTagName("part-name")
                    .item(0).getTextContent();

            System.out.println("Part ID: " + id);
            System.out.println("Part name: " + name);
        }

        input.close();
    }

    @Test
    public void testExtractDivisions() throws Exception {
        MusicXMLParser parser = new MusicXMLParser();

        Document document = parser.parse(
            new FileInputStream("MozartPianoSonata.musicxml")
        );

        int divisions = parser.extractDivisions(document);

        System.out.println("Divisions: " + divisions);

        assertTrue(divisions > 0);
    }

    @Test
    public void testExtractTimeSignature() throws Exception {
        MusicXMLParser parser = new MusicXMLParser();

        Document document = parser.parse(
            new FileInputStream("MozartPianoSonata.musicxml")
        );

        int[] timeSignature = parser.extractTimeSignature(document);

        System.out.println(
            "Time Signature: " + timeSignature[0] + "/" + timeSignature[1]
        );

        assertTrue(timeSignature[0] > 0);
        assertTrue(timeSignature[1] > 0);
    }

    @Test
    public void testExtractMusicXMLData() throws Exception {
        MusicXMLParser parser = new MusicXMLParser();

        Document document = parser.parse(
            new FileInputStream("MozartPianoSonata.musicxml")
        );

        MusicXMLData data = parser.extractMusicXMLData(document);

        System.out.println("Total measures: " + data.getMeasures().size());
        System.out.println("Key signature: " + data.getKeySignature());
        System.out.println("Divisions: " + data.getDivisions());
        System.out.println(
            "Time signature: " + data.getBeats() + "/" + data.getBeatType()
        );

        assertFalse(data.getMeasures().isEmpty());
        assertTrue(data.getDivisions() > 0);
        assertTrue(data.getBeats() > 0);
        assertTrue(data.getBeatType() > 0);
    }

    @Test
    public void testExtractChords() throws Exception {
        MusicXMLParser parser = new MusicXMLParser();

        Document document = parser.parse(
            new FileInputStream("MozartPianoSonata.musicxml")
        );

        List<Note> notes = parser.extractNotes(document);

        int chordCount = 0;

        for (Note note : notes) {
            if (note.isChord()) {
                chordCount++;
            }
        }

        System.out.println("Chord notes detected: " + chordCount);

        assertTrue(chordCount > 0);
    }

    @Test
    public void testExtractTies() throws Exception {
        MusicXMLParser parser = new MusicXMLParser();

        Document document = parser.parse(
            new FileInputStream("MozartPianoSonata.musicxml")
        );

        List<Note> notes = parser.extractNotes(document);

        int tieStartCount = 0;
        int tieStopCount = 0;

        for (Note note : notes) {
            if (note.isTieStart()) {
                tieStartCount++;
            }

            if (note.isTieStop()) {
                tieStopCount++;
            }
        }

        System.out.println("Tie starts detected: " + tieStartCount);
        System.out.println("Tie stops detected: " + tieStopCount);

        assertNotNull(notes);
    }

    @Test
    public void testExtractChordsFromMeasures() throws Exception {

        MusicXMLParser parser = new MusicXMLParser();

        Document document = parser.parse(
            new FileInputStream("MozartPianoSonata.musicxml")
        );

        MusicXMLData data = parser.extractMusicXMLData(document);

        int chordCount = 0;

        for (Measure measure : data.getMeasures()) {
            for (Note note : measure.getNotes()) {
                if (note.isChord()) {
                    chordCount++;
                }
            }
        }

        System.out.println("Chord notes in measures: " + chordCount);

        assertTrue(chordCount > 0);
    }

    @Test
    public void testMeasureNoteCount() throws Exception {

        MusicXMLParser parser = new MusicXMLParser();

        Document document = parser.parse(
            new FileInputStream("MozartPianoSonata.musicxml")
        );

        List<Note> allNotes = parser.extractNotes(document);
        MusicXMLData data = parser.extractMusicXMLData(document);

        int measureNoteCount = 0;

        for (Measure measure : data.getMeasures()) {
            measureNoteCount += measure.getNotes().size();
        }

        System.out.println("Notes from extractNotes(): " + allNotes.size());
        System.out.println("Notes from measures: " + measureNoteCount);

        assertEquals(allNotes.size(), measureNoteCount);
    }
}