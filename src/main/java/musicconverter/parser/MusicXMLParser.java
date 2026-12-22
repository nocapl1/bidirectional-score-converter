package musicconverter.parser;

import org.w3c.dom.*;

import javax.xml.parsers.*;
import java.io.*;
import org.xml.sax.*;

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

}