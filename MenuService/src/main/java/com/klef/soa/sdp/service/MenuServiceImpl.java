package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.MenuItem;
import com.klef.soa.sdp.repository.MenuRepository;

@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuRepository menuRepository;

    @Override
    public MenuItem addMenuItem(MenuItem menuItem) {
        return menuRepository.save(menuItem);
    }

    @Override
    public MenuItem getMenuItemById(Long id) {
        return menuRepository.findById(id).orElse(null);
    }

    @Override
    public List<MenuItem> getAllMenuItems() {
        return menuRepository.findAll();
    }

    @Override
    public MenuItem updateMenuItem(Long id, MenuItem menuItem) {

        MenuItem existingMenuItem =
                menuRepository.findById(id).orElse(null);

        if (existingMenuItem != null) {

            existingMenuItem.setRestaurantId(menuItem.getRestaurantId());
            existingMenuItem.setName(menuItem.getName());
            existingMenuItem.setDescription(menuItem.getDescription());
            existingMenuItem.setPrice(menuItem.getPrice());
            existingMenuItem.setCategory(menuItem.getCategory());
            existingMenuItem.setAvailable(menuItem.getAvailable());

            return menuRepository.save(existingMenuItem);
        }

        return null;
    }

    @Override
    public void deleteMenuItem(Long id) {
        menuRepository.deleteById(id);
    }
}