package basworlddashboard.api.websocket;

import basworlddashboard.api.persistence.entity.EventEntity;
import basworlddashboard.api.business.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EventWebSocketController {

    private final SimpMessagingTemplate messagingTemplate;
    private final EventService eventService;

    public void broadcastAllEvents() {
        List<EventEntity> allEvents = eventService.getAllEvents();
        messagingTemplate.convertAndSend("/topic/events", allEvents);
    }
}
