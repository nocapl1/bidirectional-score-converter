
package musicconverter.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

import org.springframework.http.ResponseEntity;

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

    //Look for request parameter file
    //MultipartFile file; receives uploaded file
    public ResponseEntity<Map<String, Object>> convert(@RequestParam("file") MultipartFile file) {

        //If empty
        if (file.isEmpty()){

            //HTTP status 400 when fails
            return ResponseEntity.badRequest().body(
                    Map.of("error", "Please uplaod a file")
            );
        }

        String filename = file.getOriginalFilename();

        //File extention check
        if (filename == null ||
            !(filename.toLowerCase().endsWith(".xml") ||
            filename.toLowerCase().endsWith(".musicxml"))){

                return ResponseEntity.badRequest().body(
                    Map.of("error", "Only XML and MusicXML files are supported")
                );
            }
        
        long filesize = file.getSize();

        //HTTP status 200 when success
        return ResponseEntity.ok(
            Map.of(
            "message", "File uploaded successfully",
            "filename", filename,
            "size", filesize
            )
        );
    }
}
