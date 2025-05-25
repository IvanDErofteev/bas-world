package basworlddashboard.api.controller;

import basworlddashboard.api.business.deserializer.EventDeserializer;
import basworlddashboard.api.eventgenerator.buisness.GeneratorService;
import basworlddashboard.api.websocket.EventWebSocketController;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@AllArgsConstructor
@RequestMapping("/api/generator")
public class GeneratorController {
    GeneratorService generatorService;
    EventDeserializer deserializer;
    private final EventWebSocketController eventWebSocketController;

    @GetMapping
    public void getEvents() {

    }

    @PostMapping
    public void generateEvents(@RequestParam long n) {

        deserializer.saveJsonToDatabase(n);
        eventWebSocketController.broadcastAllEvents();
    }
}
