package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Device;
import basworlddashboard.api.model.User;
import basworlddashboard.api.persistence.entity.DeviceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<DeviceEntity, Long> {
}
