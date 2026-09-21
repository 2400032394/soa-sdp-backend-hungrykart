package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klef.soa.sdp.dto.MenuItem;
import com.klef.soa.sdp.dto.Restaurant;
import com.klef.soa.sdp.service.SearchService;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @GetMapping
    public List<Restaurant> search(@RequestParam String keyword) {
        return searchService.search(keyword);
    }

    @GetMapping("/menu")
    public List<MenuItem> searchMenu(@RequestParam String keyword) {
        return searchService.searchMenu(keyword);
    }
}