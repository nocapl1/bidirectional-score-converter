package musicconverter.parser;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;

import musicconverter.model.Note;

import java.io.FileInputStream;
import java.util.List;

import musicconverter.model.Note;
import java.util.List;

import musicconverter.model.Measure;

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
}