package basworlddashboard.api.persistence;

import basworlddashboard.api.model.OperatingSystem;
import basworlddashboard.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperatingSystemRepository extends JpaRepository<OperatingSystem, Long> {
}
