package fontys.group.eventgenerator.buisness;

import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
    private void generate(){
        long numberBrowsers = 100;
        long numberDevices = 100;
        long numberEngines = 100;
        long numberEvents = 100;
        long numberGeolocations = 100;
        long numberItems = 100;
        long numberOSs = 100;
        long numberPages = 100;
        long numberSessions = 100;
        long numberUsers = 100;

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());

        List<Object> generatedEvents = new ArrayList<>();

        generatedEvents.add(browserGenerator.generateBrowsers(numberBrowsers,numberSessions));
        generatedEvents.add(deviceGenerator.generateDevices(numberDevices,numberSessions));
        generatedEvents.add(engineGenerator.generateEngine(numberEngines,numberSessions));
        generatedEvents.add(eventGenerator.generateEvent(numberEvents,numberSessions,numberUsers,numberPages));
        generatedEvents.add(geolocationGenerator.generateGeolocation(numberGeolocations,numberSessions));
        generatedEvents.add(itemGenerator.generateItem(numberItems,numberEvents));
        generatedEvents.add(operatingSystemGenerator.generateOperatingSystem(numberOSs,numberSessions));
        generatedEvents.add(pageGenerator.generatePage(numberPages));
        generatedEvents.add(sessionGenerator.generateSession(numberSessions,numberUsers));
        generatedEvents.add(userGenerator.generateUser(numberUsers));


        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File("Events.json"), generatedEvents);
            System.out.println("Successfully generated Events.json");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
