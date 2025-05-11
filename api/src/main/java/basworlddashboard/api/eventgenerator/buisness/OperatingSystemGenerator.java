package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.OperatingSystem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class OperatingSystemGenerator {

    public List<OperatingSystem> generateOperatingSystem(long numberOSs, long numberSessions) {
        List<OperatingSystem> operatingSystems = new ArrayList<>();
        for(int i = 0; i < numberOSs; i++) {
            OperatingSystem operatingSystem = OperatingSystem.builder()
                    .os_id((long) i+1)
                    .name(StringGenerator.generateString((int)(Math.random() * 20+4)))
                    .version("v" + (int)(Math.random() * 10) + "." + (int)(Math.random() * 10))
                    .build();
            operatingSystems.add(operatingSystem);
        }
        return operatingSystems;
    }
}
