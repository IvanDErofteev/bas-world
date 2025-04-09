package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Event;
import basworlddashboard.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
