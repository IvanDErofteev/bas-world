package fontys.group.eventgenerator.buisness;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import org.json.JSONException;
import org.springframework.stereotype.Component;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class Generator {

    static BrowserGenerator browserGenerator = new BrowserGenerator();
    static DeviceGenerator deviceGenerator = new DeviceGenerator();
    static EngineGenerator engineGenerator = new EngineGenerator();
    static EventGenerator eventGenerator = new EventGenerator();
    static GeolocationGenerator geolocationGenerator = new GeolocationGenerator();
    static ItemGenerator itemGenerator = new ItemGenerator();
    static OperatingSystemGenerator operatingSystemGenerator = new OperatingSystemGenerator();
    static PageGenerator pageGenerator = new PageGenerator();
    static SessionGenerator sessionGenerator = new SessionGenerator();
    static UserGenerator userGenerator = new UserGenerator();

    @PostConstruct
    private void generate() throws JSONException {

        long events = 20;

        List<Map<String, Object>> eventsList = new ArrayList<>();

        for (int i = 0; i < events; i++) {

            LinkedHashMap<String, Object> json = new LinkedHashMap<>();

            LinkedHashMap<String, Object> context = new LinkedHashMap<>();
            LinkedHashMap<String, Object> client = new LinkedHashMap<>();

            client.put("browser", browserGenerator.generateBrowsers(1, events));
            client.put("device", deviceGenerator.generateDevices(1, events));
            client.put("engine", engineGenerator.generateEngine(1, events));
            client.put("geolocation", geolocationGenerator.generateGeolocation(1, events));
            client.put("operatingSystem", operatingSystemGenerator.generateOperatingSystem(1, events));

            context.put("client", client);
            context.put("page", pageGenerator.generatePage(1));
            context.put("session", sessionGenerator.generateSession(1, events));
            context.put("user", userGenerator.generateUser(1));
            json.put("context", context);

            LinkedHashMap<String, Object> event = new LinkedHashMap<>();
            event.put("items", itemGenerator.generateItem(1, events));
            event.put("data", eventGenerator.generateEvent(1, events, events, events));
            json.put("event", event);

            eventsList.add(json);
        }

        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
            mapper.enable(SerializationFeature.INDENT_OUTPUT);
            mapper.writeValue(new File("Events.json"), eventsList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
