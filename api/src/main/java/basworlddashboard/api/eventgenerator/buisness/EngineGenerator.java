package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Engine;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EngineGenerator {

    public List<Engine> generateEngine(long numberEngines, long numberSessions) {
        List<Engine> engines = new ArrayList<>();
        for(int i = 0; i < numberEngines; i++) {
            Engine engine = Engine.builder()
                    .engine_id((long) i+1)
                    .name(StringGenerator.generateString((int)(Math.random() * 20+4)))
                    .version("v" + (int)(Math.random() * 10) + "." + (int)(Math.random() * 10))
                    .build();
            engines.add(engine);
        }
        return engines;
    }
}
