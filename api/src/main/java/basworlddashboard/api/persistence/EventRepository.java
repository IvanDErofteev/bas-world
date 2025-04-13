package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Event;
import basworlddashboard.api.model.User;
import basworlddashboard.api.persistence.entity.EventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<EventEntity, Long> {
}
