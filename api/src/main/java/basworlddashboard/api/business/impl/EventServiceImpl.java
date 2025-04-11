package basworlddashboard.api.business.impl;


import basworlddashboard.api.business.EventService;
import basworlddashboard.api.model.Event;
import basworlddashboard.api.persistence.EventRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EventServiceImpl  implements EventService {
    EventRepository eventRepository;

    @Override
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @Override
    public Optional<Event> getEventById(Long id) {
        return eventRepository.findById(id);
    }

    @Override
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    @Override
    public Event updateEvent(Event updatedEvent) {
        return eventRepository.findById(updatedEvent.getEvent_id())
                .map(event -> {
                    event.setSession_id(updatedEvent.getSession_id());
                    event.setUser_id(updatedEvent.getUser_id());
                    event.setPage_id(updatedEvent.getPage_id());
                    event.setEvent_name(updatedEvent.getEvent_name());
                    event.setEvent_type(updatedEvent.getEvent_type());
                    event.setEvent_subtype(updatedEvent.getEvent_subtype());
                    event.setTimestamp(updatedEvent.getTimestamp());
                    return eventRepository.save(event);
                })
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + updatedEvent.getEvent_id()));
    }


    @Override
    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
}
