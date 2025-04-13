package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Engine;
import basworlddashboard.api.model.User;
import basworlddashboard.api.persistence.entity.EngineEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EngineRepository extends JpaRepository<EngineEntity, Long> {
}
