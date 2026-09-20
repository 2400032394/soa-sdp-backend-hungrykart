package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.MenuItem;

public interface MenuService {

    MenuItem addMenuItem(MenuItem menuItem);

    MenuItem getMenuItemById(Long id);

    List<MenuItem> getAllMenuItems();

    MenuItem updateMenuItem(Long id, MenuItem menuItem);

    void deleteMenuItem(Long id);
}