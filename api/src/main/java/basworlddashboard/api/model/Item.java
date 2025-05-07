package basworlddashboard.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
