package fontys.group.eventgenerator.buisness;

import fontys.group.eventgenerator.domain.Device;

import java.util.ArrayList;
import java.util.List;

public class DeviceGenerator {

    public List<Device>  generateDevices(long numberDevices, long numberSessions) {
        List<Device> devices = new ArrayList<>();
        for(int i = 0; i < numberDevices; i++) {
            Device device = Device.builder()
                    .device_id((long) i+1)
                    .session_id((long)(Math.random() * numberSessions + 1))
                    .type(StringGenerator.generateString((int)(Math.random() * 15+6)))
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
