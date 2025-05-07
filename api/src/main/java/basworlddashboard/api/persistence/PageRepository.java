package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Page;
import basworlddashboard.api.model.User;
import basworlddashboard.api.persistence.entity.PageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PageRepository extends JpaRepository<PageEntity, Long> {
}
