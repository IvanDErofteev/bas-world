package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Page;
import basworlddashboard.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PageRepository extends JpaRepository<Page, Long> {
}
