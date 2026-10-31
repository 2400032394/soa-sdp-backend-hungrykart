
package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.klef.soa.sdp.entity.MenuItem;
import com.klef.soa.sdp.service.MenuService;

@RestController
@RequestMapping("/api/menu-items")
public class MenuController {

    @Autowired
    private MenuService menuService;

    // CREATE - Add a new menu item
    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(
            @Valid @RequestBody MenuItem menuItem) {

        MenuItem savedMenuItem = menuService.addMenuItem(menuItem);

        return new ResponseEntity<>(savedMenuItem, HttpStatus.CREATED);
    }

    // READ - Get all menu items
    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {

        return ResponseEntity.ok(menuService.getAllMenuItems());
    }

    // READ - Get menu item by ID
    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(
            @PathVariable Long id) {

        return ResponseEntity.ok(menuService.getMenuItemById(id));
    }

    // UPDATE - Update menu item
    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(
            @PathVariable Long id,
            @Valid @RequestBody MenuItem menuItem) {

        return ResponseEntity.ok(
                menuService.updateMenuItem(id, menuItem));
    }

    // DELETE - Delete menu item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(
            @PathVariable Long id) {

        menuService.deleteMenuItem(id);

        return ResponseEntity.noContent().build();
    }
}
