package basworlddashboard.api.controller;

import basworlddashboard.api.eventgenerator.buisness.EventGeneratorService;
import basworlddashboard.api.websocket.EventWebSocketController;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@AllArgsConstructor
@RequestMapping("/api/generator")
public class GeneratorController {
    private final EventGeneratorService eventGeneratorService;
    private final EventWebSocketController eventWebSocketController;

    @PostMapping
    public void generateEvents(@RequestParam long n) {
        eventGeneratorService.generateEvents(n);
        eventWebSocketController.broadcastAllEvents();
    }

    @PostMapping("/start")
    public void startContinuousGeneration() {
        eventGeneratorService.startContinuousGeneration();
        eventWebSocketController.broadcastAllEvents();
    }

    @PostMapping("/stop")
    public void stopContinuousGeneration() {
        eventGeneratorService.stopContinuousGeneration();
        eventWebSocketController.broadcastAllEvents();
    }

    @DeleteMapping
    public void deleteAllEvents() {
        eventGeneratorService.deleteAllEvents();
        eventWebSocketController.broadcastAllEvents();
    }
}
