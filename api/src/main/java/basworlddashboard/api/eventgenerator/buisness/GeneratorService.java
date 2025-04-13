package basworlddashboard.api.eventgenerator.buisness;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GeneratorService {

    BrowserGenerator browserGenerator;
    DeviceGenerator deviceGenerator;
    EngineGenerator engineGenerator;
    EventGenerator eventGenerator;
    GeolocationGenerator geolocationGenerator;
    ItemGenerator itemGenerator;
    OperatingSystemGenerator operatingSystemGenerator;
    PageGenerator pageGenerator;
    SessionGenerator sessionGenerator;
    UserGenerator userGenerator;


    public void generate(){
        long n = 100;

        long numberBrowsers = n;
        long numberDevices = n;
        long numberEngines = n;
        long numberEvents = n;
        long numberGeolocations = n;
        long numberItems = n;
        long numberOSs = n;
        long numberPages = n;
        long numberSessions = n;
        long numberUsers = n;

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
        generatedEvents.add(sessionGenerator.generateSession(numberSessions,numberUsers, numberOSs, numberBrowsers, numberDevices, numberEngines, numberGeolocations));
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
