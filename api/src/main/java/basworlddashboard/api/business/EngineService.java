package basworlddashboard.api.business;

import basworlddashboard.api.model.Engine;

import java.util.List;
import java.util.Optional;

public interface EngineService {
    List<Engine> getAllEngines();
    Optional<Engine> getEngineById(Long id);
    Engine createEngine(Engine engine);
    Engine updateEngine(Engine updatedEngine);
    void deleteEngine(Long id);
}