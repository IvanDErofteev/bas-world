package basworlddashboard.api.business;

import basworlddashboard.api.model.Event;

import java.util.List;
import java.util.Optional;

public interface EventService {
    List<Event> getAllEvents();
    Optional<Event> getEventById(Long id);
    Event createEvent(Event event);
    Event updateEvent(Event updatedEvent);
    void deleteEvent(Long id);
}
