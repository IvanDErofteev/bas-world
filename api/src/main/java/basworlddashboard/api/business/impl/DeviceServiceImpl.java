package basworlddashboard.api.business.impl;


import basworlddashboard.api.business.DeviceService;
import basworlddashboard.api.model.Device;
import basworlddashboard.api.persistence.DeviceRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class DeviceServiceImpl implements DeviceService {
    DeviceRepository deviceRepository;

    @Override
    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    @Override
    public Optional<Device> getDeviceById(Long id) {
        return deviceRepository.findById(id);
    }

    @Override
    public Device createDevice(Device device) {
        return deviceRepository.save(device);
    }

    @Override
    public Device updateDevice(Device updatedDevice) {
        return deviceRepository.findById(updatedDevice.getDevice_id())
                .map(device -> {
                    device.setSession_id(updatedDevice.getSession_id());
                    device.setType(updatedDevice.getType());
                    device.setVendor(updatedDevice.getVendor());
                    device.setModel(updatedDevice.getModel());
                    device.setScreen_width(updatedDevice.getScreen_width());
                    device.setScreen_height(updatedDevice.getScreen_height());
                    return deviceRepository.save(device);
                })
                .orElseThrow(() ->
                        new RuntimeException("Device not found with id: " + updatedDevice.getDevice_id()));
    }


    @Override
    public void deleteDevice(Long id) {
        deviceRepository.deleteById(id);
    }
}
