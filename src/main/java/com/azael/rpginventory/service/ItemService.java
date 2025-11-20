package com.azael.rpginventory.service;

import com.azael.rpginventory.model.Item;
import com.azael.rpginventory.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public List<Item> findAll() {
        return repository.findAll();
    }

    public Item findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No encuentro el item"));
    }

    public Item save(Item item) {
        return repository.save(item);
    }

    public Item update(Long id, Item item) {
        Item existing = findById(id);
        existing.setName(item.getName());
        existing.setType(item.getType());
        existing.setRarity(item.getRarity());
        existing.setPower(item.getPower());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
