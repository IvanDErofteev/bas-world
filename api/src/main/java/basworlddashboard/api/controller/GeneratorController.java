package basworlddashboard.api.controller;

import basworlddashboard.api.business.deserializer.EventDeserializer;
import basworlddashboard.api.eventgenerator.buisness.GeneratorService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@AllArgsConstructor
@RequestMapping("/api/generator")
public class GeneratorController {
    GeneratorService generatorService;
    EventDeserializer deserializer;

    @GetMapping
    public void getEvents() {

    }

    @PostMapping
    public void generateEvents(@RequestParam long n) {
        deserializer.saveJsonToDatabase(n);
    }
}
