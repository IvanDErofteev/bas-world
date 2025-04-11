package eventgenerator.buisness;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class GeneratorService {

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

    public void generate(){
        long numberBrowsers = 1;
        long numberDevices = 1;
        long numberEngines = 1;
        long numberEvents = 1;
        long numberGeolocations = 1;
        long numberItems = 1;
        long numberOSs = 1;
        long numberPages = 1;
        long numberSessions = 1;
        long numberUsers = 1;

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
