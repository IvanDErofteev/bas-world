package basworlddashboard.api.business;

import basworlddashboard.api.model.Event;
import basworlddashboard.api.persistence.entity.EventEntity;

import java.util.List;
import java.util.Optional;

public interface EventService {
    List<EventEntity> getAllEvents();
    Optional<EventEntity> getEventById(Long id);
    EventEntity createEvent(EventEntity event);
    EventEntity updateEvent(EventEntity updatedEvent);
    void deleteEvent(Long id);
}
