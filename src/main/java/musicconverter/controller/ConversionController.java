
package musicconverter.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

import org.springframework.http.ResponseEntity;

import musicconverter.parser.MusicXMLParser;
import musicconverter.model.MusicXMLData;
import org.w3c.dom.Document;
import java.io.InputStream;

@RestController //handles HTTP requests & returns responses
@RequestMapping("/api") //Base URL

//Class - ConversionController 
//Handles requests of music conversion
public class ConversionController {

    //Get request; for retrieve information
    @GetMapping("/test")
    public String test() {
    return "Music Converter API is running!";
    }

    //Accepts post requests; sends data to server
    @PostMapping("/convert")
    
    public MusicXMLData convert(@RequestParam("file") MultipartFile file)
            throws Exception {

        MusicXMLParser parser = new MusicXMLParser();

        InputStream inputStream = file.getInputStream();

        Document document = parser.parse(inputStream);

        return parser.extractMusicXMLData(document);
    }
}
