package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Page;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class PageGenerator {

    public List<Page> generatePage(long numberPages){
        List<Page> pages = new ArrayList<>();
        for(int i = 0; i < numberPages; i++){
            String title = StringGenerator.generateString((int)(Math.random() * 15+6));
            Page page = Page.builder()
                    .page_id((long) i+1)
                    .title(title)
                    .url("https://www.basworld.com/vehicles/used/" + title)
                    .canonical_url("https://www.basworld.com/vehicles/used/" + title)
                    .design_size(StringGenerator.generateString((int)(Math.random() * 30+8)))
                    .build();
            pages.add(page);
        }
        return pages;
    }

}
