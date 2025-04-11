package basworlddashboard.api.business.impl;

import basworlddashboard.api.business.EngineService;
import basworlddashboard.api.model.Engine;
import basworlddashboard.api.persistence.EngineRepository;

import java.util.List;
import java.util.Optional;

public class EngineServiceImpl implements EngineService {
    EngineRepository engineRepository;

    @Override
    public List<Engine> getAllEngines() {
        return engineRepository.findAll();
    }

    @Override
    public Optional<Engine> getEngineById(Long id) {
        return engineRepository.findById(id);
    }

    @Override
    public Engine createEngine(Engine Engine) {
        return engineRepository.save(Engine);
    }

    @Override
    public Engine updateEngine(Engine updatedEngine) {
        return engineRepository.findById(updatedEngine.getEngine_id())
                .map(engine -> {
                    engine.setSession_id(updatedEngine.getSession_id());
                    engine.setName(updatedEngine.getName());
                    engine.setVersion(updatedEngine.getVersion());
                    return engineRepository.save(engine);
                })
                .orElseThrow(() ->
                        new RuntimeException("Engine not found with id: " + updatedEngine.getEngine_id()));
    }



    @Override
    public void deleteEngine(Long id) {
        engineRepository.deleteById(id);
    }
}

