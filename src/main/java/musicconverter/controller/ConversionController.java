
package musicconverter.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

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
    public Map<String, Object> convert(@RequestParam("file") MultipartFile file) {

        String filename = file.getOriginalFilename();
        long filesize = file.getSize();

        return Map.of(
            "message", "File uploaded successfully",
            "filename", filename,
            "size", filesize
        );
    }
}
