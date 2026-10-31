
package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.client.RestaurantClient;
import com.klef.soa.sdp.dto.RestaurantResponse;
import com.klef.soa.sdp.entity.MenuItem;
import com.klef.soa.sdp.repository.MenuRepository;
import com.klef.soa.sdp.exception.ResourceNotFoundException;

@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private RestaurantClient restaurantClient;

    // Check whether restaurant exists and is available
    private void validateRestaurant(Long restaurantId) {

        RestaurantResponse restaurant =
                restaurantClient.getRestaurantById(restaurantId);

        if (restaurant == null) {
            throw new ResourceNotFoundException(
                    "Restaurant not found with ID: " + restaurantId);
        }

        if (!Boolean.TRUE.equals(restaurant.getAvailable())) {
            throw new RuntimeException(
                    "Restaurant is currently unavailable");
        }
    }

    // CREATE - Add menu item
    @Override
    public MenuItem addMenuItem(MenuItem menuItem) {

        validateRestaurant(menuItem.getRestaurantId());

        return menuRepository.save(menuItem);
    }

    // READ - Get menu item by ID
    @Override
    public MenuItem getMenuItemById(Long id) {

        return menuRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Menu item not found with ID: " + id));
    }

    // READ - Get all menu items
    @Override
    public List<MenuItem> getAllMenuItems() {
        return menuRepository.findAll();
    }

    // UPDATE - Update menu item
    @Override
    public MenuItem updateMenuItem(Long id, MenuItem menuItem) {

        MenuItem existingMenuItem =
                menuRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Menu item not found with ID: " + id));

        validateRestaurant(menuItem.getRestaurantId());

        existingMenuItem.setRestaurantId(menuItem.getRestaurantId());
        existingMenuItem.setName(menuItem.getName());
        existingMenuItem.setDescription(menuItem.getDescription());
        existingMenuItem.setPrice(menuItem.getPrice());
        existingMenuItem.setCategory(menuItem.getCategory());
        existingMenuItem.setAvailable(menuItem.getAvailable());

        return menuRepository.save(existingMenuItem);
    }

    // DELETE - Delete menu item
    @Override
    public void deleteMenuItem(Long id) {

        MenuItem existingMenuItem =
                menuRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Menu item not found with ID: " + id));

        menuRepository.delete(existingMenuItem);
    }
}
