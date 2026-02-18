package com.example.webtechass2.repository.restaurant;

import com.example.webtechass2.model.restaurant.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByCategoryIgnoreCase(String category);

    List<MenuItem> findByAvailableTrue();

    List<MenuItem> findByNameContainingIgnoreCase(String name);
}
