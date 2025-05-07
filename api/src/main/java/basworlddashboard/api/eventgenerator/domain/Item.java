package basworlddashboard.api.eventgenerator.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Item {
    private Long item_id;
    private Long event_id;
    private String name;
    private String brand;
    private String affiliation;
    private String category;
    private String category2;
    private String variant;
    private String list_id;
    private String list_name;
    private Long index;
    private Double price;
    private Long quantity;
}
