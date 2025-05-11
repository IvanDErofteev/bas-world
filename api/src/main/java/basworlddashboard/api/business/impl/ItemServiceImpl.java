package basworlddashboard.api.business.impl;


import basworlddashboard.api.business.ItemService;
import basworlddashboard.api.model.Item;
import basworlddashboard.api.persistence.ItemRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ItemServiceImpl {
    ItemRepository itemRepository;
//
//    @Override
//    public List<Item> getAllItems() {
//        return itemRepository.findAll();
//    }
//
//    @Override
//    public Optional<Item> getItemById(Long id) {
//        return itemRepository.findById(id);
//    }
//
//    @Override
//    public Item createItem(Item item) {
//        return itemRepository.save(item);
//    }
//
//    @Override
//    public Item updateItem(Item updatedItem) {
//        return itemRepository.findById(updatedItem.getItem_id())
//                .map(item -> {
//                    item.setEvent_id(updatedItem.getEvent_id());
//                    item.setName(updatedItem.getName());
//                    item.setBrand(updatedItem.getBrand());
//                    item.setAffiliation(updatedItem.getAffiliation());
//                    item.setCategory(updatedItem.getCategory());
//                    item.setCategory2(updatedItem.getCategory2());
//                    item.setVariant(updatedItem.getVariant());
//                    item.setList_id(updatedItem.getList_id());
//                    item.setList_name(updatedItem.getList_name());
//                    item.setIndex(updatedItem.getIndex());
//                    item.setPrice(updatedItem.getPrice());
//                    item.setQuantity(updatedItem.getQuantity());
//                    return itemRepository.save(item);
//                })
//                .orElseThrow(() ->
//                        new RuntimeException("Item not found with id: " + updatedItem.getItem_id()));
//    }
//
//
//    @Override
//    public void deleteItem(Long id) {
//        itemRepository.deleteById(id);
//    }
}
