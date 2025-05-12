package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Device;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class DeviceGenerator {

    public List<Device>  generateDevices(long numberDevices, long numberSessions) {
        List<Device> devices = new ArrayList<>();
        List<String> deviceNames = new ArrayList<>(Arrays.asList("Computer", "Phone", "Tablet"));
        for(int i = 0; i < numberDevices; i++) {
            Device device = Device.builder()
                    .device_id((long) i+1)
                    .type(deviceNames.get((int)(Math.random()*deviceNames.size())))
                    .vendor(StringGenerator.generateString((int)(Math.random() * 25+4)))
                    .model(StringGenerator.generateString((int)(Math.random() * 30+4)))
                    .screen_width((long)(Math.random() * 1120 + 801))
                    .screen_height((long)(Math.random() * 480 + 601))
                    .build();
            devices.add(device);
        }
        return devices;
    }
}
