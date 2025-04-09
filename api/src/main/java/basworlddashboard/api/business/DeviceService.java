package basworlddashboard.api.business;

import basworlddashboard.api.model.Device;

import java.util.List;
import java.util.Optional;

public interface DeviceService {
    List<Device> getAllDevices();
    Optional<Device> getDeviceById(Long id);
    Device createDevice(Device device);
    Device updateDevice(Device updatedDevice);
    void deleteDevice(Long id);
}
