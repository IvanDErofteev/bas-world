package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Session;
import basworlddashboard.api.model.User;
import basworlddashboard.api.persistence.entity.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<SessionEntity, Long> {
}
