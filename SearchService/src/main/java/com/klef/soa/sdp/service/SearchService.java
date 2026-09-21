package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.dto.MenuItem;
import com.klef.soa.sdp.dto.Restaurant;

public interface SearchService {

    List<Restaurant> search(String keyword);

    List<MenuItem> searchMenu(String keyword);
}