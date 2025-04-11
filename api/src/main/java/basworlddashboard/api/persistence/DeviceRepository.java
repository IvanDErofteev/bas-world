package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Device;
import basworlddashboard.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long> {
}
