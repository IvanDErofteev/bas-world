package fontys.group.eventgenerator.buisness;

import fontys.group.eventgenerator.domain.Device;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DeviceGenerator {

    public List<Device>  generateDevices(long numberDevices, long numberSessions) {
        List<Device> devices = new ArrayList<>();
        List<String> types = Arrays.asList("Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Laptop", "Desktop", "Desktop", "Desktop", "Desktop", "Desktop", "Desktop", "Desktop", "Desktop", "Desktop", "Desktop", "Tablet", "Tablet", "Tablet", "Tablet", "Tablet", "Tablet", "Tablet", "Smartphone", "Smartphone", "Smartphone", "Smartphone", "Smartphone", "Smartphone", "Smartphone", "Smartphone", "Smart TV", "Smart TV", "Smart TV", "Smart TV", "Smart TV");
        List<String> vendors = Arrays.asList("Dell", "HP", "Apple", "Lenovo", "Asus", "Acer", "MSI", "Razer", "Microsoft", "Samsung", "LG", "Huawei", "Toshiba", "Alienware", "Gigabyte", "Framework", "System76", "Fujitsu", "Panasonic", "Sony", "Dell", "HP", "Lenovo", "Acer", "Apple", "MSI", "CyberPowerPC", "Alienware", "Asus", "Intel", "Apple", "Samsung", "Microsoft", "Lenovo", "Amazon", "Huawei", "Xiaomi", "Apple", "Samsung", "Google", "OnePlus", "Xiaomi", "Sony", "Motorola", "Huawei", "LG", "Samsung", "Sony", "TCL", "Hisense");
        List<String> models = Arrays.asList("XPS 15", "Pavilion 14", "MacBook Pro M3", "ThinkPad X1 Carbon", "ROG Zephyrus G14", "Aspire 7", "Modern 15", "Blade 15", "Surface Laptop 5", "Galaxy Book3 Pro", "Gram 17", "MateBook X Pro", "Satellite Pro", "Aurora R13", "Aero 16", "Framework Laptop 13", "Lemur Pro", "Lifebook U939X", "Toughbook 55", "VAIO SX14", "OptiPlex 7000", "Envy Desktop", "ThinkCentre M90a", "Aspire C27", "Mac Studio", "MAG Infinite", "Gamer Xtreme VR", "Aurora R15", "ProArt Station", "NUC 13 Pro", "iPad Air", "Galaxy Tab S9", "Surface Pro 9", "Yoga Tab 13", "Fire HD 10", "MatePad Pro", "Pad 6", "iPhone 15", "Galaxy S24", "Pixel 8", "OnePlus 12", "Redmi Note 13 Pro", "Xperia 1 V", "Moto G Power", "P60 Pro", "C3 OLED", "Neo QLED 8K", "Bravia XR A95L", "6-Series Roku TV", "ULED X");
        long number = (long)(Math.random() * types.size());
        for(int i = 0; i < numberDevices; i++) {
            Device device = Device.builder()
                    .device_id((long) i+1)
                    .session_id((long)(Math.random() * numberSessions + 1))
                    .type(types.get((int) number))
                    .vendor(vendors.get((int) number))
                    .model(models.get((int) number))
                    .screen_width((long)(Math.random() * 1120 + 801))
                    .screen_height((long)(Math.random() * 480 + 601))
                    .build();
            devices.add(device);
        }
        return devices;
    }
}
