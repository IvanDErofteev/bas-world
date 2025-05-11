package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class ItemGenerator {

    private static final List<String> NAMES = List.of("Tractor", "Truck", "Machinery");
    private static final List<String> BRANDS = List.of("Volvo", "Scania", "MAN", "Mercedes-Benz", "DAF", "Iveco", "Renault", "Kenworth", "Peterbilt", "Freightliner", "Mack", "Western Star", "International", "Hino", "Isuzu", "Foton", "Tata", "Kamaz", "Ford", "Hyundai");
    private final Random random = new Random();
    public List<Item> generateItem(long numberItems, long numberEvents){
        List<Item> items = new ArrayList<>();
        for(int i = 0; i < numberItems; i++){
            Item item = Item.builder()
                    .item_id((long) i+1)
                    .event_id((long)(Math.random() * numberEvents + 1))
                    .name(getRandomName())
                    .brand(getRandomBrand())
                    .affiliation(StringGenerator.generateString((int)(Math.random() * 55+6)))
                    .category(StringGenerator.generateString((int)(Math.random() * 55+6)))
                    .category2(StringGenerator.generateString((int)(Math.random() * 55+6)))
                    .variant(StringGenerator.generateString((int)(Math.random() * 55+6)))
                    .list_id(""+((long)(Math.random() * 20+1)))
                    .list_name(StringGenerator.generateString((int)(Math.random() * 15+6)))
                    .index((long)(Math.random()*20+1))
                    .price((double)Math.round((Math.random() * 605 +251)*100)/100)
                    .quantity((long)(Math.random()*15+1))
                    .build();
            items.add(item);
        }
        return items;
    }

    private String getRandomName() {
        return NAMES.get(random.nextInt(NAMES.size()));
    }
    private String getRandomBrand() {
        return BRANDS.get(random.nextInt(BRANDS.size()));
    }
}
