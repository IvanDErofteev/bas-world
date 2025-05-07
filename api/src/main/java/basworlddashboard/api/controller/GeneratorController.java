package basworlddashboard.api.controller;

import basworlddashboard.api.business.deserializer.EventDeserializer;
import basworlddashboard.api.eventgenerator.buisness.GeneratorService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public void generateEvents(long n) {
        deserializer.saveJsonToDatabase(n);
    }
}
