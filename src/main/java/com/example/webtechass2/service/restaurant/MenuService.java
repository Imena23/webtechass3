package com.example.webtechass2.service.restaurant;

import com.example.webtechass2.model.restaurant.MenuItem;
import com.example.webtechass2.repository.restaurant.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MenuService {

    @Autowired
    private MenuRepository menuRepository;

    public List<MenuItem> getAllMenuItems() {
        return menuRepository.findAll();
    }

    public Optional<MenuItem> getMenuItemById(Long id) {
        return menuRepository.findById(id);
    }

    public List<MenuItem> getMenuItemsByCategory(String category) {
        return menuRepository.findByCategoryIgnoreCase(category);
    }

    public List<MenuItem> getAvailableMenuItems() {
        return menuRepository.findByAvailableTrue();
    }

    public List<MenuItem> searchMenuItems(String name) {
        return menuRepository.findByNameContainingIgnoreCase(name);
    }

    public MenuItem addMenuItem(MenuItem menuItem) {
        return menuRepository.save(menuItem);
    }

    public MenuItem toggleAvailability(Long id) {
        Optional<MenuItem> itemOptional = menuRepository.findById(id);
        if (itemOptional.isPresent()) {
            MenuItem item = itemOptional.get();
            item.setAvailable(!item.isAvailable());
            return menuRepository.save(item);
        }
        return null;
    }

    public boolean deleteMenuItem(Long id) {
        if (menuRepository.existsById(id)) {
            menuRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
