package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Browser;
import basworlddashboard.api.model.User;
import basworlddashboard.api.persistence.entity.BrowserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BrowserRepository extends JpaRepository<BrowserEntity, Long> {
}
