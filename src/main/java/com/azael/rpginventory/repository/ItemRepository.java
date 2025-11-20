package com.azael.rpginventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.azael.rpginventory.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {
}