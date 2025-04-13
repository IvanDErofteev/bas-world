package basworlddashboard.api.business.deserializer;

import basworlddashboard.api.model.*;
import basworlddashboard.api.persistence.entity.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Getter
@AllArgsConstructor
public class EventData {
    private final List<Browser> browsers;
    private final List<Device> devices;
    private final List<Engine> engines;
    private final List<Event> events;
    private final List<Geolocation> geolocations;
    private final List<Item> items;
    private final List<OperatingSystem> operatingSystems;
    private final List<Page> pages;
    private final List<Session> sessions;
    private final List<User> users;
}