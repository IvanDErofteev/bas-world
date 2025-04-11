package basworlddashboard.api.business.deserializer;

import basworlddashboard.api.model.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class EventDeserializer {

    private static final int browserIndex = 0;
    private static final int deviceIndex = 1;
    private static final int engineIndex = 2;
    private static final int eventIndex = 3;
    private static final int geolocationIndex = 4;
    private static final int itemIndex = 5;
    private static final int osIndex = 6;
    private static final int pageIndex = 7;
    private static final int sessionIndex = 8;
    private static final int userIndex = 9;



    private static final String jsonFilePath = "Events.json";

    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
    private List<List<Object>> eventData;


    public EventDeserializer() {
        loadJson();
    }

    private void loadJson() {
        try {
            eventData = mapper.readValue(
                    new File(jsonFilePath),
                    new TypeReference<List<List<Object>>>() {}
            );
        } catch (IOException e) {
            System.err.println("Error loading JSON file: " + e.getMessage());
            // Makes it empty just IF it can't read it, but this shouldn't happen
            eventData = Collections.emptyList();
        }
    }

    public List<Browser> deserializeBrowsers() {
        if (eventData.isEmpty() || eventData.size() <= browserIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(browserIndex),
                new TypeReference<List<Browser>>() {}
        );
    }

    public List<Device> deserializeDevices() {
        if (eventData.isEmpty() || eventData.size() <= deviceIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(deviceIndex),
                new TypeReference<List<Device>>() {}
        );
    }

    public List<Engine> deserializeEngines() {
        if (eventData.isEmpty() || eventData.size() <= engineIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(engineIndex),
                new TypeReference<List<Engine>>() {}
        );
    }

    public List<Event> deserializeEvents() {
        if (eventData.isEmpty() || eventData.size() <= eventIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(eventIndex),
                new TypeReference<List<Event>>() {}
        );
    }

    public List<Geolocation> deserializeGeolocations() {
        if (eventData.isEmpty() || eventData.size() <= geolocationIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(geolocationIndex),
                new TypeReference<List<Geolocation>>() {}
        );
    }

    public List<Item> deserializeItems() {
        if (eventData.isEmpty() || eventData.size() <= itemIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(itemIndex),
                new TypeReference<List<Item>>() {}
        );
    }

    public List<OperatingSystem> deserializeOperatingSystems() {
        if (eventData.isEmpty() || eventData.size() <= osIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(osIndex),
                new TypeReference<List<OperatingSystem>>() {}
        );
    }

    public List<Page> deserializePages() {
        if (eventData.isEmpty() || eventData.size() <= pageIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(pageIndex),
                new TypeReference<List<Page>>() {}
        );
    }

    public List<Session> deserializeSessions() {
        if (eventData.isEmpty() || eventData.size() <= sessionIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(sessionIndex),
                new TypeReference<List<Session>>() {}
        );
    }

    public List<User> deserializeUsers() {
        if (eventData.isEmpty() || eventData.size() <= userIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(userIndex),
                new TypeReference<List<User>>() {}
        );
    }

    public EventData deserializeAll() {
        return new EventData(
                deserializeBrowsers(),
                deserializeDevices(),
                deserializeEngines(),
                deserializeEvents(),
                deserializeGeolocations(),
                deserializeItems(),
                deserializeOperatingSystems(),
                deserializePages(),
                deserializeSessions(),
                deserializeUsers()
        );
    }
}
