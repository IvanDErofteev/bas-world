package basworlddashboard.api.business.impl;


import basworlddashboard.api.business.EventService;
import basworlddashboard.api.model.Event;
import basworlddashboard.api.persistence.EventRepository;
import basworlddashboard.api.persistence.entity.EventEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EventServiceImpl  implements EventService {
    EventRepository eventRepository;

    @Override
    public List<EventEntity> getAllEvents() {
        return eventRepository.findAll();
    }

    @Override
    public Optional<EventEntity> getEventById(Long id) {
        return eventRepository.findById(id);
    }

    @Override
    public EventEntity createEvent(EventEntity event) {
        return eventRepository.save(event);
    }

    @Override
    public EventEntity updateEvent(EventEntity updatedEvent) {
        return eventRepository.findById(updatedEvent.getEvent_id())
                .map(event -> {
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
