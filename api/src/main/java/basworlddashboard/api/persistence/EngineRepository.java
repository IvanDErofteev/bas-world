package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Engine;
import basworlddashboard.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EngineRepository extends JpaRepository<Engine, Long> {
}
