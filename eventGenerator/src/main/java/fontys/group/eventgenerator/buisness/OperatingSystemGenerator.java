package fontys.group.eventgenerator.buisness;

import fontys.group.eventgenerator.domain.OperatingSystem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OperatingSystemGenerator {

    List<String> systems = Arrays.asList("Windows", "Linux", "macOS");

    public List<OperatingSystem> generateOperatingSystem(long numberOSs, long numberSessions) {
        List<OperatingSystem> operatingSystems = new ArrayList<>();
        for(int i = 0; i < numberOSs; i++) {
            OperatingSystem operatingSystem = OperatingSystem.builder()
                    .os_id((long) i+1)
                    .session_id((long)(Math.random() * numberSessions + 1))
                    .name(systems.get((int)(Math.random() * systems.size())))
                    .version("v" + (int)(Math.random() * 10) + "." + (int)(Math.random() * 10))
                    .build();
            operatingSystems.add(operatingSystem);
        }
        return operatingSystems;
    }
}
