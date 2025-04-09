package basworlddashboard.api.business;

import basworlddashboard.api.model.Item;

import java.util.List;
import java.util.Optional;

public interface ItemService {
    List<Item> getAllItems();
    Optional<Item> getItemById(Long id);
    Item createItem(Item item);
    Item updateItem(Item updatedItem);
    void deleteItem(Long id);
}
