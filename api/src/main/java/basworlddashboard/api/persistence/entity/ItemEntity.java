package basworlddashboard.api.persistence.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.mapping.Join;

@Entity
@Table(name = "items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemEntity {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long item_id;

    @ManyToOne
    @JoinColumn(name = "event_id")
    @JsonIgnore
    private EventEntity event;

    private String name;
    private String brand;
    private String affiliation;
    private String category;
    private String category2;
    private String variant;
    private String list_id;
    private String list_name;
    @Column(name = "item_index")
    private Long index;
    private Double price;
    private Long quantity;
}