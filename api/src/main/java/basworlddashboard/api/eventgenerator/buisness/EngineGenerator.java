package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Engine;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class EngineGenerator {

    List<String> browserName = new ArrayList<>(Arrays.asList("WebKit", "Blink", "Gecko", "Presto", "Trident"));

    public List<Engine> generateEngine(long numberEngines, long numberSessions) {
        List<Engine> engines = new ArrayList<>();
        for(int i = 0; i < numberEngines; i++) {
            Engine engine = Engine.builder()
                    .engine_id((long) i+1)
                    .name(browserName.get((int)(Math.random()*browserName.size())))
                    .version("v" + (int)(Math.random() * 10) + "." + (int)(Math.random() * 10))
                    .build();
            engines.add(engine);
        }
        return engines;
    }
}
