package com.klef.soa.sdp.dto;

import lombok.Data;

@Data
public class Restaurant {

    private Long id;
    private String name;
    private String location;
    private String contact;
    private Double rating;
    private Boolean available;
}