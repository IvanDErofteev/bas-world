package basworlddashboard.api.controller;

import basworlddashboard.api.business.EventService;
import basworlddashboard.api.model.Event;
import basworlddashboard.api.persistence.entity.EventEntity;
import basworlddashboard.api.websocket.EventWebSocketController;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@AllArgsConstructor
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;
    private final EventWebSocketController eventWebSocketController;

    @GetMapping
    public List<EventEntity> getAllEvents() {
        return eventService.getAllEvents();
    }

    @PostMapping
    public EventEntity createEvent(@RequestBody EventEntity event) {
        EventEntity created = eventService.createEvent(event);
        eventWebSocketController.broadcastAllEvents();
        return created;
    }

    @PutMapping("/{id}")
    public EventEntity updateEvent(@PathVariable Long id, @RequestBody EventEntity updatedEvent) {
        updatedEvent.setEvent_id(id);
        EventEntity updated = eventService.updateEvent(updatedEvent);
        eventWebSocketController.broadcastAllEvents();
        return updated;
    }

    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        eventWebSocketController.broadcastAllEvents();
    }
}
