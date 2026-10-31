
package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.MenuItem;

public interface MenuService {

    // CREATE
    MenuItem addMenuItem(MenuItem menuItem);

    // READ BY ID
    MenuItem getMenuItemById(Long id);

    // READ ALL
    List<MenuItem> getAllMenuItems();

    // UPDATE
    MenuItem updateMenuItem(Long id, MenuItem menuItem);

    // DELETE
    void deleteMenuItem(Long id);
}
